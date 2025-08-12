package com.revopoint.ai.agent.bmsys.prompt.service.impl;

import com.revopoint.ai.agent.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTemplateBo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTemplate;
import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTemplateTag;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.mapper.PromptTemplateMapper;
import com.revopoint.ai.agent.bmsys.prompt.mapper.PromptTemplateTagMapper;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTemplateService;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTagService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 提示词模版Service业务层处理
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@RequiredArgsConstructor
@Service
public class PromptTemplateServiceImpl implements PromptTemplateService {

    private final PromptTemplateMapper baseMapper;
    private final PromptTemplateTagMapper promptTemplateTagMapper;
    private final PromptTagService promptTagService;

    /**
     * 查询提示词模版
     *
     * @param id 主键
     * @return 提示词模版
     */
    @Override
    public PromptTemplateVo queryById(Long id) {
        PromptTemplateVo vo = baseMapper.selectVoById(id);
        loadTemplateTags(vo);
        return vo;
    }

    /**
     * 分页查询提示词模版列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 提示词模版分页列表
     */
    @Override
    public TableDataInfo<PromptTemplateVo> queryPageList(PromptTemplateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PromptTemplate> lqw = buildQueryWrapper(bo);
        Page<PromptTemplateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        // 批量加载关联的标签信息
        batchLoadTemplateTags(result.getRecords());

        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的提示词模版列表
     *
     * @param bo 查询条件
     * @return 提示词模版列表
     */
    @Override
    public List<PromptTemplateVo> queryList(PromptTemplateBo bo) {
        LambdaQueryWrapper<PromptTemplate> lqw = buildQueryWrapper(bo);
        List<PromptTemplateVo> list = baseMapper.selectVoList(lqw);

        // 批量加载关联的标签信息
        batchLoadTemplateTags(list);

        return list;
    }

    private LambdaQueryWrapper<PromptTemplate> buildQueryWrapper(PromptTemplateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PromptTemplate> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getTitle()), PromptTemplate::getTitle, bo.getTitle());
        lqw.like(StringUtils.isNotBlank(bo.getDescription()), PromptTemplate::getDescription, bo.getDescription());
        lqw.like(StringUtils.isNotBlank(bo.getSystemPrompt()), PromptTemplate::getSystemPrompt, bo.getSystemPrompt());
        lqw.like(StringUtils.isNotBlank(bo.getModel()), PromptTemplate::getModel, bo.getModel());
        lqw.eq(bo.getTemperature() != null, PromptTemplate::getTemperature, bo.getTemperature());
        lqw.eq(bo.getTopP() != null, PromptTemplate::getTopP, bo.getTopP());
        lqw.eq(bo.getFrequencyPenalty() != null, PromptTemplate::getFrequencyPenalty, bo.getFrequencyPenalty());
        lqw.eq(bo.getPresencePenalty() != null, PromptTemplate::getPresencePenalty, bo.getPresencePenalty());
        lqw.eq(bo.getSearchMode() != null, PromptTemplate::getSearchMode, bo.getSearchMode());
        lqw.eq(StringUtils.isNotBlank(bo.getMcpServers()), PromptTemplate::getMcpServers, bo.getMcpServers());
        lqw.eq(bo.getSortOrder() != null, PromptTemplate::getSortOrder, bo.getSortOrder());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), PromptTemplate::getStatus, bo.getStatus());

        // 按标签筛选
        if (bo.getTags() != null && !bo.getTags().isEmpty()) {
            String tagIds = bo.getTags().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
            lqw.inSql(PromptTemplate::getId, "SELECT template_id FROM prompt_template_tag WHERE tag_id IN (" + tagIds + ")");
        }

        return lqw;
    }

    /**
     * 新增提示词模版
     *
     * @param bo 提示词模版
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PromptTemplateBo bo) {
        PromptTemplate add = MapstructUtils.convert(bo, PromptTemplate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            // 处理标签关联
            saveTemplateTags(add.getId(), bo.getTags());
        }
        return flag;
    }

    /**
     * 修改提示词模版
     *
     * @param bo 提示词模版
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PromptTemplateBo bo) {
        PromptTemplate update = MapstructUtils.convert(bo, PromptTemplate.class);
        validEntityBeforeSave(update);
        boolean flag = baseMapper.updateById(update) > 0;
        if (flag) {
            // 先删除旧的标签关联，再添加新的关联
            promptTemplateTagMapper.deleteByTemplateId(bo.getId());
            saveTemplateTags(bo.getId(), bo.getTags());
        }
        return flag;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PromptTemplate entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 保存模板标签关联关系
     *
     * @param templateId 模板ID
     * @param tagIds     标签ID列表
     */
    private void saveTemplateTags(Long templateId, List<Long> tagIds) {
        if (tagIds != null && !tagIds.isEmpty()) {
            List<PromptTemplateTag> templateTags = tagIds.stream()
                    .map(tagId -> new PromptTemplateTag(templateId, tagId))
                    .collect(Collectors.toList());
            promptTemplateTagMapper.insertBatch(templateTags);
        }
    }

    /**
     * 为模板加载关联的标签信息
     *
     * @param vo 模板视图对象
     */
    private void loadTemplateTags(PromptTemplateVo vo) {
        if (vo != null && vo.getId() != null) {
            List<Long> tagIds = promptTemplateTagMapper.selectTagIdsByTemplateId(vo.getId());
            if (tagIds != null && !tagIds.isEmpty()) {
                List<PromptTagVo> tags = tagIds.stream()
                        .map(promptTagService::queryById)
                        .collect(Collectors.toList());
                vo.setTags(tags);
            }
        }
    }

    /**
     * 批量为模板加载关联的标签信息（性能优化版本）
     *
     * @param templates 模板列表
     */
    private void batchLoadTemplateTags(List<PromptTemplateVo> templates) {
        if (templates == null || templates.isEmpty()) {
            return;
        }

        // 收集所有模板ID
        List<Long> templateIds = templates.stream()
                .map(PromptTemplateVo::getId)
                .filter(id -> id != null)
                .collect(Collectors.toList());

        if (templateIds.isEmpty()) {
            return;
        }

        // 批量查询模板-标签关联关系
        List<PromptTemplateTag> templateTagRelations = promptTemplateTagMapper.selectByTemplateIds(templateIds);

        // 收集所有标签ID
        List<Long> tagIds = templateTagRelations.stream()
                .map(PromptTemplateTag::getTagId)
                .distinct()
                .collect(Collectors.toList());

        if (tagIds.isEmpty()) {
            return;
        }

        List<PromptTagVo> tags = promptTagService.queryByIds(tagIds);
        Map<Long, PromptTagVo> tagMap = tags.stream().collect(Collectors.toMap(PromptTagVo::getId, tag -> tag));


        // 按模板ID分组关联关系
        Map<Long, List<PromptTemplateTag>> templateTagMap = templateTagRelations.stream()
                .collect(Collectors.groupingBy(PromptTemplateTag::getTemplateId));

        // 为每个模板设置标签信息
        for (PromptTemplateVo template : templates) {
            List<PromptTemplateTag> relations = templateTagMap.get(template.getId());
            if (relations != null && !relations.isEmpty()) {
                List<PromptTagVo> filterTags = relations.stream()
                        .map(relation -> tagMap.get(relation.getTagId()))
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                template.setTags(filterTags);
            }
        }
    }

    /**
     * 校验并批量删除提示词模版信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        // 先删除关联的标签关系
        for (Long id : ids) {
            promptTemplateTagMapper.deleteByTemplateId(id);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}

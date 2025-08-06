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
import com.revopoint.ai.agent.bmsys.prompt.mapper.PromptTemplateMapper;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTemplateService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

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

    /**
     * 查询提示词模版
     *
     * @param id 主键
     * @return 提示词模版
     */
    @Override
    public PromptTemplateVo queryById(Long id){
        return baseMapper.selectVoById(id);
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
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PromptTemplate> buildQueryWrapper(PromptTemplateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PromptTemplate> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), PromptTemplate::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), PromptTemplate::getDescription, bo.getDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getSystemPrompt()), PromptTemplate::getSystemPrompt, bo.getSystemPrompt());
        lqw.eq(StringUtils.isNotBlank(bo.getModel()), PromptTemplate::getModel, bo.getModel());
        lqw.eq(bo.getTemperature() != null, PromptTemplate::getTemperature, bo.getTemperature());
        lqw.eq(bo.getTopP() != null, PromptTemplate::getTopP, bo.getTopP());
        lqw.eq(bo.getFrequencyPenalty() != null, PromptTemplate::getFrequencyPenalty, bo.getFrequencyPenalty());
        lqw.eq(bo.getPresencePenalty() != null, PromptTemplate::getPresencePenalty, bo.getPresencePenalty());
        lqw.eq(bo.getSearchMode() != null, PromptTemplate::getSearchMode, bo.getSearchMode());
        lqw.eq(StringUtils.isNotBlank(bo.getMcpServers()), PromptTemplate::getMcpServers, bo.getMcpServers());
        lqw.eq(bo.getSortOrder() != null, PromptTemplate::getSortOrder, bo.getSortOrder());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), PromptTemplate::getStatus, bo.getStatus());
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
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PromptTemplate entity){
        //TODO 做一些数据校验,如唯一约束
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
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}

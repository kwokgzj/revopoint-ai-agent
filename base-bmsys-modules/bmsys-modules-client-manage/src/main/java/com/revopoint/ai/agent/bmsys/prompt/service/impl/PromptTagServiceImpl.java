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
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTagBo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTag;
import com.revopoint.ai.agent.bmsys.prompt.mapper.PromptTagMapper;
import com.revopoint.ai.agent.bmsys.prompt.mapper.PromptTemplateTagMapper;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTagService;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;

/**
 * 提示词标签管理Service业务层处理
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@RequiredArgsConstructor
@Service
public class PromptTagServiceImpl implements PromptTagService {

    private final PromptTagMapper baseMapper;
    private final PromptTemplateTagMapper promptTemplateTagMapper;

    /**
     * 查询提示词标签管理
     *
     * @param id 主键
     * @return 提示词标签管理
     */
    @Override
    public PromptTagVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询提示词标签管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 提示词标签管理分页列表
     */
    @Override
    public TableDataInfo<PromptTagVo> queryPageList(PromptTagBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PromptTag> lqw = buildQueryWrapper(bo);
        Page<PromptTagVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的提示词标签管理列表
     *
     * @param bo 查询条件
     * @return 提示词标签管理列表
     */
    @Override
    public List<PromptTagVo> queryList(PromptTagBo bo) {
        LambdaQueryWrapper<PromptTag> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PromptTag> buildQueryWrapper(PromptTagBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PromptTag> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, PromptTag::getId, bo.getId());
        lqw.like(StringUtils.isNotBlank(bo.getTagName()), PromptTag::getTagName, bo.getTagName());
        lqw.eq(bo.getSortOrder() != null, PromptTag::getSortOrder, bo.getSortOrder());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), PromptTag::getStatus, bo.getStatus());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            PromptTag::getCreateTime ,params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.between(params.get("beginUpdateTime") != null && params.get("endUpdateTime") != null,
            PromptTag::getUpdateTime ,params.get("beginUpdateTime"), params.get("endUpdateTime"));
        return lqw;
    }

    /**
     * 新增提示词标签管理
     *
     * @param bo 提示词标签管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PromptTagBo bo) {
        PromptTag add = MapstructUtils.convert(bo, PromptTag.class);
        validEntityBeforeSave(add);
        Date now = new Date();
        add.setCreateTime(now);
        add.setUpdateTime(now);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改提示词标签管理
     *
     * @param bo 提示词标签管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PromptTagBo bo) {
        PromptTag update = MapstructUtils.convert(bo, PromptTag.class);
        validEntityBeforeSave(update);
        update.setUpdateTime(new Date());
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PromptTag entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除提示词标签管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            // 检查标签是否被模板使用
            for (Long tagId : ids) {
                int count = promptTemplateTagMapper.countByTagId(tagId);
                if (count > 0) {
                    PromptTagVo tag = queryById(tagId);
                    String tagName = tag != null ? tag.getTagName() : "ID:" + tagId;
                    throw new ServiceException("标签[" + tagName + "]正在被" + count + "个模板使用，无法删除");
                }
            }
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 根据ID列表批量查询标签
     *
     * @param ids 标签ID列表
     * @return 标签列表
     */
    @Override
    public List<PromptTagVo> queryByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();
        }
        return baseMapper.selectVoList(Wrappers.lambdaQuery(PromptTag.class)
            .in(PromptTag::getId, ids));
    }
}

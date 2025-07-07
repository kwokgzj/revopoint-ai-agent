package com.revopoint.ai.agent.bmsys.client.service.impl;

import cn.hutool.core.util.IdUtil;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.bo.ModelBo;
import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.vo.ModelVo;
import com.revopoint.ai.agent.bmsys.client.domain.Model;
import com.revopoint.ai.agent.bmsys.client.mapper.ModelMapper;
import com.revopoint.ai.agent.bmsys.client.service.ModelService;

import java.util.*;

/**
 * 模型管理Service业务层处理
 *
 * @author yyc
 * @date 2025-06-23
 */
@RequiredArgsConstructor
@Service
public class ModelServiceImpl implements ModelService {

    private final ModelMapper baseMapper;

    /**
     * 查询模型管理
     *
     * @param id 主键
     * @return 模型管理
     */
    @Override
    public ModelVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询模型管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模型管理分页列表
     */
    @Override
    public TableDataInfo<ModelVo> queryPageList(ModelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Model> lqw = buildQueryWrapper(bo);
        Page<ModelVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的模型管理列表
     *
     * @param bo 查询条件
     * @return 模型管理列表
     */
    @Override
    public List<ModelVo> queryList(ModelBo bo) {
        LambdaQueryWrapper<Model> lqw = buildQueryWrapper(bo);
        lqw.orderByAsc(Model::getSortOrder);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Model> buildQueryWrapper(ModelBo bo) {
        LambdaQueryWrapper<Model> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getName()), Model::getName, bo.getName());
        lqw.like(StringUtils.isNotBlank(bo.getDisplayName()), Model::getDisplayName, bo.getDisplayName());
        lqw.eq(StringUtils.isNotBlank(bo.getIcon()), Model::getIcon, bo.getIcon());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription()), Model::getDescription, bo.getDescription());
        lqw.eq(Objects.nonNull(bo.getContextSize()), Model::getContextSize, bo.getContextSize());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), Model::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), Model::getStatus, bo.getStatus());
//        lqw.eq(bo.getCreatedAt() != null, Model::getCreatedAt, bo.getCreatedAt());
//        lqw.eq(bo.getUpdatedAt() != null, Model::getUpdatedAt, bo.getUpdatedAt());
        return lqw;
    }

    /**
     * 新增模型管理
     *
     * @param bo 模型管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ModelBo bo) {
        Model add = MapstructUtils.convert(bo, Model.class);
        validEntityBeforeSave(add);
        add.setId(IdUtil.getSnowflakeNextId());
        // 手动转为逗号分隔的字符串
        add.setAbilities(String.join(",", bo.getAbilityList()));
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模型管理
     *
     * @param bo 模型管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ModelBo bo) {
        Model update = MapstructUtils.convert(bo, Model.class);
        validEntityBeforeSave(update);
        update.setAbilities(String.join(",", bo.getAbilityList()));
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     * 模型名称为唯一标识
     */
    private void validEntityBeforeSave(Model entity) {
        //TODO 做一些数据校验,如唯一约束
        if (entity == null) {
            throw new ServiceException("实体数据不能为空");
        }

        // 创建 Lambda 查询条件
        LambdaQueryWrapper<Model> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Model::getName, entity.getName());

        // 如果是更新操作，排除当前记录
        if (entity.getId() != null) {
            wrapper.ne(Model::getId, entity.getId());
        }

        // 执行查询
        boolean exists = baseMapper.selectCount(wrapper) > 0;

        if (exists) {
            throw new ServiceException("模型名称已存在");
        }
    }

    /**
     * 校验并批量删除模型管理信息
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
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    // 完整Service层示例
    private boolean isNameExist(String name) {
        return baseMapper.exists(Wrappers.<Model>lambdaQuery()
                .eq(Model::getName, name));
    }

    public static void main(String[] args) {
        System.out.println(IdUtil.getSnowflakeNextId());
    }

}

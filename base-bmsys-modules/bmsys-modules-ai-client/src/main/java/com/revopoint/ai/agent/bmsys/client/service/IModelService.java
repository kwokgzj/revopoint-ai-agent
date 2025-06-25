package com.revopoint.ai.agent.bmsys.client.service;

import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.vo.ModelVo;
import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.bo.ModelBo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 模型管理Service接口
 *
 * @author yyc
 * @date 2025-06-23
 */
public interface IModelService {

    /**
     * 查询模型管理
     *
     * @param id 主键
     * @return 模型管理
     */
    ModelVo queryById(Long id);

    /**
     * 分页查询模型管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 模型管理分页列表
     */
    TableDataInfo<ModelVo> queryPageList(ModelBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的模型管理列表
     *
     * @param bo 查询条件
     * @return 模型管理列表
     */
    List<ModelVo> queryList(ModelBo bo);

    /**
     * 新增模型管理
     *
     * @param bo 模型管理
     * @return 是否新增成功
     */
    Boolean insertByBo(ModelBo bo);

    /**
     * 修改模型管理
     *
     * @param bo 模型管理
     * @return 是否修改成功
     */
    Boolean updateByBo(ModelBo bo);

    /**
     * 校验并批量删除模型管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

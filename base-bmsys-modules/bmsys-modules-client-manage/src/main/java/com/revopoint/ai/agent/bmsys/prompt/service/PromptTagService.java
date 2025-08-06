package com.revopoint.ai.agent.bmsys.prompt.service;

import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTagBo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 提示词标签管理Service接口
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
public interface PromptTagService {

    /**
     * 查询提示词标签管理
     *
     * @param id 主键
     * @return 提示词标签管理
     */
    PromptTagVo queryById(Long id);

    /**
     * 分页查询提示词标签管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 提示词标签管理分页列表
     */
    TableDataInfo<PromptTagVo> queryPageList(PromptTagBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的提示词标签管理列表
     *
     * @param bo 查询条件
     * @return 提示词标签管理列表
     */
    List<PromptTagVo> queryList(PromptTagBo bo);

    /**
     * 新增提示词标签管理
     *
     * @param bo 提示词标签管理
     * @return 是否新增成功
     */
    Boolean insertByBo(PromptTagBo bo);

    /**
     * 修改提示词标签管理
     *
     * @param bo 提示词标签管理
     * @return 是否修改成功
     */
    Boolean updateByBo(PromptTagBo bo);

    /**
     * 校验并批量删除提示词标签管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据ID列表批量查询标签
     *
     * @param ids 标签ID列表
     * @return 标签列表
     */
    List<PromptTagVo> queryByIds(Collection<Long> ids);
}

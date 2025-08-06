package com.revopoint.ai.agent.bmsys.prompt.service;

import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTemplateBo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 提示词模版Service接口
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
public interface PromptTemplateService {

    /**
     * 查询提示词模版
     *
     * @param id 主键
     * @return 提示词模版
     */
    PromptTemplateVo queryById(Long id);

    /**
     * 分页查询提示词模版列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 提示词模版分页列表
     */
    TableDataInfo<PromptTemplateVo> queryPageList(PromptTemplateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的提示词模版列表
     *
     * @param bo 查询条件
     * @return 提示词模版列表
     */
    List<PromptTemplateVo> queryList(PromptTemplateBo bo);

    /**
     * 新增提示词模版
     *
     * @param bo 提示词模版
     * @return 是否新增成功
     */
    Boolean insertByBo(PromptTemplateBo bo);

    /**
     * 修改提示词模版
     *
     * @param bo 提示词模版
     * @return 是否修改成功
     */
    Boolean updateByBo(PromptTemplateBo bo);

    /**
     * 校验并批量删除提示词模版信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}

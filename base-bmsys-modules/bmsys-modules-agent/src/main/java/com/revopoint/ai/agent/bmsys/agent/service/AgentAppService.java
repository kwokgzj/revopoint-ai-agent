package com.revopoint.ai.agent.bmsys.agent.service;

import com.revopoint.ai.agent.bmsys.agent.domain.bo.AgentAppBo;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppBriefVo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppVo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 通用智能体APPService接口
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
public interface AgentAppService {

    /**
     * 查询通用智能体APP
     *
     * @param id 主键
     * @return 通用智能体APP
     */
    AgentAppVo queryById(Long id);

    /**
     * 分页查询通用智能体APP列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 通用智能体APP分页列表
     */
    TableDataInfo<AgentAppVo> queryPageList(AgentAppBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的通用智能体APP列表
     *
     * @param bo 查询条件
     * @return 通用智能体APP列表
     */
    List<AgentAppVo> queryList(AgentAppBo bo);

    /**
     * 新增通用智能体APP
     *
     * @param bo 通用智能体APP
     * @return 是否新增成功
     */
    Boolean insertByBo(AgentAppBo bo);

    /**
     * 修改通用智能体APP
     *
     * @param bo 通用智能体APP
     * @return 是否修改成功
     */
    Boolean updateByBo(AgentAppBo bo);

    /**
     * 校验并批量删除通用智能体APP信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 获取启用的智能体
     *
     * @return
     */
    List<AgentAppBriefVo> getEnableApps();


    /**
     * 批量授权智能体
     *
     * @param bo 批量授权信息
     * @return 是否成功
     */
    int batchAuth(BatchAuthBo bo);
}

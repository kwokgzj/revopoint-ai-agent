/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file SysAgentGrantLogService.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-05-23
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-05-23   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.agent.service;

import com.revopoint.ai.agent.bmsys.agent.domain.vo.SysAgentGrantLogVo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.system.domain.bo.SysOperLogBo;

/**
 * @author zhangjian
 * @date 2025/05/23 14:54
 **/
public interface SysAgentGrantLogService {

    /**
     * 查询智能体授权操作日志列表
     *
     * @param operLog
     * @param pageQuery
     * @return
     */
    TableDataInfo<SysAgentGrantLogVo> selectPageAgentGrantLogList(SysOperLogBo operLog, PageQuery pageQuery);
}

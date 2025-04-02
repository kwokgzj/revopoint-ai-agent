/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyAgentService.java
 *   @brief 普通用户智能体相关服务
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-01
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-01   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.system.domain.vo.DifyAppVo;

import java.util.List;

/**
 * 普通用户智能体相关服务
 *
 * @author zhangjian
 * @date 2025/04/01 15:49
 **/
public interface DifyAgentService {
    /**
     * 获取用户可用的智能体
     *
     * @param userId     当前用户的ID
     * @param superAdmin 是否为超管
     * @return
     */
    List<DifyAppVo> getUserAvailableAgents(Long userId, boolean superAdmin);

    /**
     * 获取智能体对话地址
     *
     * @param userId
     * @param appcode 智能体编码
     * @return
     */
    String getDifyAppChatUrl(Long userId, String appcode);
}

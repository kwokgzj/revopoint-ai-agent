/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file AgentChatService.java
 *   @brief 智能体聊天服务
 *
 *   @author zhangjian
 *   @version 1.0.1
 *   @date 2025-05-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-05-07   | 1.0.1      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.service;

import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppBriefVo;

import java.util.List;

/**
 * 智能体聊天服务
 *
 * @author zhangjian
 * @date 2025/05/07 14:23
 **/
public interface AgentChatService {

    /**
     * 查询用户可用的智能体列表
     * @param userId
     * @param superAdmin
     * @return
     */
    List<AgentAppBriefVo> getUserAvailableAgents(Long userId, boolean superAdmin);

    /**
     * 获取智能体对话地址
     *
     * @param userId
     * @param appcode 智能体编码
     * @return
     */
    String getAppChatUrl(Long userId, String appcode);
}

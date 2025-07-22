/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessageSyncResp.java
 *   @brief 同步会话消息响应体
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-07-21
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-21   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.domain.chat;

import lombok.Data;

/**
 * 同步会话消息响应体
 *
 * @author zhangjian
 * @date 2025/07/21 16:38
 **/
@Data
public class ChatMessageSyncResp {
    /**
     * 同步后的消息块条数
     */
    private Integer blockCount;
    /**
     * 同步后的消息条数
     */
    private Integer messageCount;
    /**
     * 会话版本号
     */
    private Integer sessionVersion;
}

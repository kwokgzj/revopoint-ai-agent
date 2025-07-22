/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessageSyncReq.java
 *   @brief 同步消息请求体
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

import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatMessage;
import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatMessageBlock;
import lombok.Data;

import java.util.List;

/**
 * 同步消息请求体
 *
 * @author zhangjian
 * @date 2025/07/21 16:37
 **/
@Data
public class ChatMessageVo {

    /**
     * 消息ID列表
     */
    private List<ChatMessage> messages;


    /**
     * 消息块列表
     */
    private List<ChatMessageBlock> messageBlocks;

    /**
     * 会话版本
     */
    private Integer sessionVersion;


}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatModelUsage.java
 *   @brief 大模型用量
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


package com.revopoint.ai.agent.bmsys.client.domain.chatsession.entity;

/**
 * 大模型用量
 *
 * @author zhangjian
 * @date 2025/07/21 14:07
 **/
public class ChatModelUsage {
    private long completionTokens;
    private long inputTokens;
    private long outputTokens;
    private long promptTokens;
    private long totalTokens;
}

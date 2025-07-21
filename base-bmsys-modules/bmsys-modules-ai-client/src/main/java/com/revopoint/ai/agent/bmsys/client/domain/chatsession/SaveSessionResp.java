/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file CreateSessionResp.java
 *   @brief 创建会话响应体
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-07-18
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-18   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.domain.chatsession;

import lombok.Data;

/**
 * 创建会话响应体
 *
 * @author zhangjian
 * @date 2025/07/18 15:19
 **/
@Data
public class SaveSessionResp {

    /**
     * 会话ID
     */
    private String sessionId;

    /**
     * 会话版本号
     */
    private Integer version;


    /**
     * 消息数量
     */
    private Integer messageCount;

}

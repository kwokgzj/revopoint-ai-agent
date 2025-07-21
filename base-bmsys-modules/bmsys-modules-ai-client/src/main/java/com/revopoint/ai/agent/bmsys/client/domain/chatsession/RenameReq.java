/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file RenameReq.java
 *   @brief 重命名请求体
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


package com.revopoint.ai.agent.bmsys.client.domain.chatsession;

import lombok.Data;

/**
 * 重命名请求体
 *
 * @author zhangjian
 * @date 2025/07/21 15:12
 **/
@Data
public class RenameReq {

    /**
     * 新标题
     */
    private String title;

}

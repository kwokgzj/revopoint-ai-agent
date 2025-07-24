/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file HeathCheckController.java
 *   @brief 客户端心跳检测
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-07-24
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-24   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaIgnore;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 客户端心跳检测
 *
 * @author zhangjian
 * @date 2025/07/24 11:09
 **/
@RestController
public class HeathCheckController {

    /**
     * 健康检查接口
     */
    @SaIgnore
    @RequestMapping("/api/client-health")
    public void healthCheck() {
        // 目前仅返回200 OK状态表示服务正常
    }

}

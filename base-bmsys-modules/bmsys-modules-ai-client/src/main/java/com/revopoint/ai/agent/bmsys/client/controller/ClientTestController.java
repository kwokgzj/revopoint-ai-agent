/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ClientTestController.java
 *   @brief 测试客户端API接口
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-06-19
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-06-19   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaIgnore;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试客户端API接口
 *
 * @author zhangjian
 * @date 2025/06/19 10:45
 **/
@RequestMapping("/ai-client")
@RestController
public class ClientTestController {

    @SaIgnore
    @GetMapping("/demo")
    public R<String> demo() {
        // 测试接口，返回一个简单的字符串
        return R.ok("Hello, this is a test response from AI Client!");
    }


}

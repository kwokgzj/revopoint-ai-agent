/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpServerListController.java
 *   @brief 客户端获取McpServer列表接口
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-07-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-07   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.revopoint.ai.agent.bmsys.client.domain.mcp.vo.MCPServerResp;
import com.revopoint.ai.agent.bmsys.client.service.McpServerService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 客户端获取McpServer列表接口
 *
 * @author zhangjian
 * @date 2025/07/07 15:57
 **/
@Slf4j
@RestController
@RequestMapping("/api/mcp")
public class McpServerListController {

    @Resource
    McpServerService mcpServerService;


    /**
     * 获取MCP服务器列表
     *
     * @return
     */
    @SaCheckLogin
    @GetMapping("/servers")
    public R<MCPServerResp> getMcpServerList() {
        Long userId = LoginHelper.getUserId();
        MCPServerResp mcpServerResp = mcpServerService.getMcpServerList(userId);
        return R.ok(mcpServerResp);
    }

}

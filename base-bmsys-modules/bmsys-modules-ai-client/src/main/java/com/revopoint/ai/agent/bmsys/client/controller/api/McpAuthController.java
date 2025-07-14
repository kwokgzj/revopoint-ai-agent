/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpAuthController.java
 *   @brief MCP调用的Auth认证控制器
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-07-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-07   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.client.config.McpAuthProperties;
import com.revopoint.ai.agent.bmsys.client.domain.mcp.bo.McpAuthResult;
import com.revopoint.ai.agent.bmsys.client.service.McpAuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

/**
 * MCP调用的Auth认证控制器
 * <p>
 * 提供MCP服务的JWT令牌认证功能，验证客户端访问权限
 *
 * @author zhangjian
 * @date 2025/07/07 13:34
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class McpAuthController {

    private final McpAuthProperties mcpAuthProperties;
    private final McpAuthService mcpAuthService;

    /**
     * MCP认证接口
     * <p>
     * 验证客户端提供的JWT令牌，检查是否有权限访问指定的MCP服务
     *
     * @param request  HTTP请求对象
     * @param response HTTP响应对象
     */
    @SaIgnore
    @RequestMapping("/internal/mcp/auth")
    public void authenticate(HttpServletRequest request, HttpServletResponse response) {
        log.debug("MCP authentication request received from: {}", request.getRemoteAddr());

        try {
            // 1. 提取并验证认证令牌
            String authToken = extractAuthToken(request);
            if (authToken == null) {
                setErrorResponse(response, HttpStatus.UNAUTHORIZED, "Authentication token is missing");
                return;
            }

            // 2. 提取并验证MCP服务器信息
            Optional<String> mcpServerName = extractMcpServerName(request);
            if (mcpServerName.isEmpty()) {
                setErrorResponse(response, HttpStatus.BAD_REQUEST, "Invalid MCP server URL");
                return;
            }

            // 3. 验证JWT令牌并检查权限（委托给Service层处理）
            McpAuthResult authResult = mcpAuthService.validateTokenAndPermissions(authToken, mcpServerName.get());
            if (!authResult.isValid()) {
                setErrorResponse(response, authResult.getHttpStatus(), authResult.getErrorMessage());
                return;
            }

            // 4. 认证成功
            response.setStatus(HttpStatus.OK.value());
            log.info("MCP authentication successful for server: {} from IP: {}, user: {}",
                    mcpServerName.get(), request.getRemoteAddr(),
                    authResult.getUserInfo() != null ? authResult.getUserInfo().getUserId() : "unknown");

        } catch (Exception e) {
            log.error("Unexpected error during MCP authentication", e);
            setErrorResponse(response, HttpStatus.INTERNAL_SERVER_ERROR, "Authentication service error");
        }
    }

    /**
     * 从请求头中提取认证令牌
     */
    private String extractAuthToken(HttpServletRequest request) {
        String authToken = request.getHeader(mcpAuthProperties.getAuthHeader());
        if (StrUtil.isBlank(authToken)) {
            log.warn("Authentication token is missing from request header: {}",
                    mcpAuthProperties.getAuthHeader());
            return null;
        }

        // 安全考虑：只记录token的前几位用于调试
        log.debug("Auth token received: {}...", authToken.substring(0, Math.min(10, authToken.length())));
        return authToken.trim();
    }

    /**
     * 从请求头中提取MCP服务器名称
     */
    private Optional<String> extractMcpServerName(HttpServletRequest request) {
        String mcpServerUrl = request.getHeader(mcpAuthProperties.getMcpServerUrlHeader());

        if (StrUtil.isBlank(mcpServerUrl)) {
            log.warn("MCP server URL is missing from request header: {}",
                    mcpAuthProperties.getMcpServerUrlHeader());
            return Optional.empty();
        }

        log.debug("MCP server URL: {}", mcpServerUrl);

        // 验证URL前缀
        String urlPrefix = mcpAuthProperties.getMcpServerUrlPrefix();
        if (!mcpServerUrl.startsWith(urlPrefix)) {
            log.warn("Invalid MCP server URL prefix. Expected: {}, Actual: {}",
                    urlPrefix, mcpServerUrl);
            return Optional.empty();
        }

        // 提取服务器名称
        String mcpServer = mcpServerUrl.substring(urlPrefix.length());
        String[] pathSegments = mcpServer.split("/");

        if (pathSegments.length == 0 || StrUtil.isBlank(pathSegments[0])) {
            log.warn("Cannot extract server name from MCP URL: {}", mcpServerUrl);
            return Optional.empty();
        }

        String serverName = pathSegments[0].trim().toLowerCase();
        log.debug("Extracted MCP server name: {}", serverName);

        return Optional.of(serverName);
    }

    /**
     * 设置错误响应
     */
    private void setErrorResponse(HttpServletResponse response, HttpStatus status, String message) {
        response.setStatus(status.value());
        log.warn("MCP authentication failed: {} (HTTP {})", message, status.value());
    }
}
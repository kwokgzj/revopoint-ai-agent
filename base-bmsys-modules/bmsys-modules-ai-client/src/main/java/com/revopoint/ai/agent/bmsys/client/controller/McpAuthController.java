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

package com.revopoint.ai.agent.bmsys.client.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.client.config.McpAuthProperties;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtProperties;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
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

    /**
     * JWT工具类实例
     */
    private JwtHelper jwtHelper;

    /**
     * 初始化JWT工具类
     * 在Bean创建后自动执行，配置JWT相关参数
     */
    @PostConstruct
    public void initJwtHelper() {
        try {
            JwtProperties jwtProperties = buildJwtProperties();
            this.jwtHelper = new JwtHelper(jwtProperties);
            jwtHelper.init();
            log.info("MCP Auth JWT Helper initialized successfully");
        } catch (Exception e) {
            log.error("Failed to initialize MCP Auth JWT Helper", e);
            throw new IllegalStateException("JWT Helper initialization failed", e);
        }
    }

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

            // 3. 验证JWT令牌并检查权限
            AuthResult authResult = validateTokenAndPermissions(authToken, mcpServerName.get());
            if (!authResult.isValid()) {
                setErrorResponse(response, authResult.getHttpStatus(), authResult.getErrorMessage());
                return;
            }

            // 4. 认证成功
            response.setStatus(HttpStatus.OK.value());
            log.info("MCP authentication successful for server: {} from IP: {}",
                    mcpServerName.get(), request.getRemoteAddr());

        } catch (Exception e) {
            log.error("Unexpected error during MCP authentication", e);
            setErrorResponse(response, HttpStatus.INTERNAL_SERVER_ERROR, "Authentication service error");
        }
    }

    /**
     * 构建JWT属性配置
     */
    private JwtProperties buildJwtProperties() {
        JwtProperties jwtProperties = new JwtProperties();
        jwtProperties.setPublicKey(mcpAuthProperties.getMcpJwtPublicKey());
        jwtProperties.setPrivateKey(mcpAuthProperties.getMcpJwtPrivateKey());
        jwtProperties.setDefaultExpireTime(mcpAuthProperties.getMcpJwtExpiration());
        jwtProperties.setDefaultAudience(mcpAuthProperties.getMcpJwtAudience());
        return jwtProperties;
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
     * 验证JWT令牌并检查权限
     */
    private AuthResult validateTokenAndPermissions(String authToken, String mcpServerName) {
        try {
            // 解析JWT令牌
            JwtPayload jwtPayload = jwtHelper.parseToken(authToken, mcpAuthProperties.getMcpJwtAudience());
            if (jwtPayload == null) {
                log.warn("Invalid JWT token provided");
                return AuthResult.failure(HttpStatus.UNAUTHORIZED, "Invalid authentication token");
            }

            // 检查权限
            Collection<String> permissions = jwtPayload.getPermissions();
            if (CollectionUtil.isEmpty(permissions)) {
                log.warn("JWT token contains no permissions");
                return AuthResult.failure(HttpStatus.FORBIDDEN, "No permissions granted");
            }

            log.debug("JWT token permissions: {}", permissions);

            // 特殊测试使用
            if (permissions.contains("*")) {
                log.info("Wildcard permission '*' found, granting access to all MCP servers");
                return AuthResult.success();
            }

            // 验证是否有访问指定服务器的权限
            if (!permissions.contains(mcpServerName)) {
                log.warn("Access denied for MCP server: {}. Available permissions: {}",
                        mcpServerName, permissions);
                return AuthResult.failure(HttpStatus.FORBIDDEN,
                        "Insufficient permissions for requested MCP server");
            }

            return AuthResult.success();

        } catch (Exception e) {
            log.error("JWT token validation failed", e);
            return AuthResult.failure(HttpStatus.UNAUTHORIZED, "Token validation failed");
        }
    }

    /**
     * 设置错误响应
     */
    private void setErrorResponse(HttpServletResponse response, HttpStatus status, String message) {
        response.setStatus(status.value());
        log.warn("MCP authentication failed: {} (HTTP {})", message, status.value());
    }

    /**
     * 认证结果封装类
     */
    private static class AuthResult {
        private final boolean valid;
        private final HttpStatus httpStatus;
        private final String errorMessage;

        private AuthResult(boolean valid, HttpStatus httpStatus, String errorMessage) {
            this.valid = valid;
            this.httpStatus = httpStatus;
            this.errorMessage = errorMessage;
        }

        public static AuthResult success() {
            return new AuthResult(true, HttpStatus.OK, null);
        }

        public static AuthResult failure(HttpStatus status, String message) {
            return new AuthResult(false, status, message);
        }

        public boolean isValid() {
            return valid;
        }

        public HttpStatus getHttpStatus() {
            return httpStatus;
        }

        public String getErrorMessage() {
            return errorMessage;
        }
    }
}
/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpAuthServiceImpl.java
 *   @brief MCP认证服务实现类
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

package com.revopoint.ai.agent.bmsys.client.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.revopoint.ai.agent.bmsys.client.config.McpAuthProperties;
import com.revopoint.ai.agent.bmsys.client.domain.mcp.bo.McpAuthResult;
import com.revopoint.ai.agent.bmsys.client.service.McpAuthService;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * MCP认证服务实现类
 * <p>
 * 提供MCP服务的JWT令牌认证和生成功能的具体实现
 *
 * @author zhangjian
 * @date 2025/07/07 13:34
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class McpAuthServiceImpl implements McpAuthService {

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
            log.info("MCP Auth JWT Helper initialized successfully");
        } catch (Exception e) {
            log.error("Failed to initialize MCP Auth JWT Helper", e);
            throw new IllegalStateException("JWT Helper initialization failed", e);
        }
    }

    @Override
    public McpAuthResult validateTokenAndPermissions(String authToken, String mcpServerName) {
        try {
            // 解析JWT令牌
            JwtPayload jwtPayload = jwtHelper.parseToken(authToken, mcpAuthProperties.getMcpJwtAudience());
            if (jwtPayload == null) {
                log.warn("Invalid JWT token provided");
                return McpAuthResult.failure(HttpStatus.UNAUTHORIZED, "Invalid authentication token");
            }

            // 检查权限
            Collection<String> permissions = jwtPayload.getPermissions();
            if (CollectionUtil.isEmpty(permissions)) {
                log.warn("JWT token contains no permissions");
                return McpAuthResult.failure(HttpStatus.FORBIDDEN, "No permissions granted");
            }

            log.debug("JWT token permissions: {}", permissions);

            // 特殊测试使用 - 通配符权限
            if (permissions.contains("*")) {
                log.info("Wildcard permission '*' found, granting access to all MCP servers");
                return McpAuthResult.success(jwtPayload);
            }

            // 验证是否有访问指定服务器的权限
            if (!permissions.contains(mcpServerName)) {
                log.warn("Access denied for MCP server: {}. Available permissions: {}",
                        mcpServerName, permissions);
                return McpAuthResult.failure(HttpStatus.FORBIDDEN,
                        "Insufficient permissions for requested MCP server");
            }

            // 认证成功，构建用户信息
            return McpAuthResult.success(jwtPayload);

        } catch (Exception e) {
            log.error("JWT token validation failed", e);
            return McpAuthResult.failure(HttpStatus.UNAUTHORIZED, "Token validation failed");
        }
    }

    @Override
    public String generateMcpToken(String userId, List<String> permissions) {
        return generateMcpToken(userId, permissions, mcpAuthProperties.getMcpJwtExpiration());
    }

    @Override
    public String generateMcpToken(String userId, List<String> permissions, long expireTime) {
        try {
            JwtPayload payload = new JwtPayload();
            payload.setUserId(userId);
            payload.setPermissions(permissions);
            payload.setAud(mcpAuthProperties.getMcpJwtAudience());

            String token = jwtHelper.createToken(payload, expireTime);
            log.info("Generated MCP token for user: {} with permissions: {}", userId, permissions);
            return token;

        } catch (Exception e) {
            log.error("Failed to generate MCP token for user: {}", userId, e);
            throw new RuntimeException("Token generation failed", e);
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

}
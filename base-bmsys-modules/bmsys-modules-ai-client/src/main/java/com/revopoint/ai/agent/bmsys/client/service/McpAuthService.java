/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpAuthService.java
 *   @brief MCP认证服务接口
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

package com.revopoint.ai.agent.bmsys.client.service;

import com.revopoint.ai.agent.bmsys.client.domain.mcp.bo.McpAuthResult;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;

import java.util.List;

/**
 * MCP认证服务接口
 * <p>
 * 提供MCP服务的JWT令牌认证和生成功能
 *
 * @author zhangjian
 * @date 2025/07/07 13:34
 */
public interface McpAuthService {

    /**
     * 验证JWT令牌并检查MCP服务器访问权限
     *
     * @param authToken     JWT认证令牌
     * @param mcpServerName MCP服务器名称
     * @return 认证结果
     */
    McpAuthResult validateTokenAndPermissions(String authToken, String mcpServerName);

    /**
     * 为指定用户生成MCP访问JWT令牌
     *
     * @param userId      用户ID
     * @param permissions 权限列表
     * @return JWT令牌
     */
    String generateMcpToken(String userId, List<String> permissions);

    /**
     * 为指定用户生成MCP访问JWT令牌（带过期时间）
     *
     * @param userId      用户ID
     * @param permissions 权限列表
     * @param expireTime  过期时间（秒）
     * @return JWT令牌
     */
    String generateMcpToken(String userId, List<String> permissions, long expireTime);

}
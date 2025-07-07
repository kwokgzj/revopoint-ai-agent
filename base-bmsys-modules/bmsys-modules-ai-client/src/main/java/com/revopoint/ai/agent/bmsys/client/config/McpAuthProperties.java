/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpAuthProperties.java
 *   @brief MCP认证配置属性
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


package com.revopoint.ai.agent.bmsys.client.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * MCP认证配置属性
 *
 * @author zhangjian
 * @date 2025/07/07 13:46
 **/
@Data
@Component
@ConfigurationProperties(prefix = "mcp-auth")
public class McpAuthProperties {

    /**
     * MCP Auth认证请求头
     */
    private String authHeader = "x-revopoint-mcp-auth";

    /**
     * MCP Server URL请求头
     */
    private String mcpServerUrlHeader = "x-original-uri";


    /**
     * MCP Server URL前缀
     */
    private String mcpServerUrlPrefix = "/mcp/";

    /**
     * MCP JWT密钥(公钥)
     */
    private String mcpJwtPublicKey;

    /**
     * MCP JWT密钥(私钥)
     */
    private String mcpJwtPrivateKey;


    /**
     * MCP JWT过期时间，单位秒
     */
    private Long mcpJwtExpiration = 86400 * 365L; // 单位秒，默认1年

    /**
     * MCP JWT受众
     */
    private String mcpJwtAudience = "mcp-gateway"; // 默认受众为mcp-gateway

}

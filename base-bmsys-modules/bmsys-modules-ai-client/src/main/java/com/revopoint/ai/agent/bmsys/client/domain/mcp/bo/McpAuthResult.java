/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpAuthResult.java
 *   @brief MCP认证结果封装类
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

package com.revopoint.ai.agent.bmsys.client.domain.mcp.bo;

import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;
import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * MCP认证结果封装类
 *
 * @author zhangjian
 * @date 2025/07/07 13:34
 */
@Getter
public class McpAuthResult {
    private final boolean valid;
    private final HttpStatus httpStatus;
    private final String errorMessage;
    private final JwtPayload userInfo;

    private McpAuthResult(boolean valid, HttpStatus httpStatus, String errorMessage, JwtPayload userInfo) {
        this.valid = valid;
        this.httpStatus = httpStatus;
        this.errorMessage = errorMessage;
        this.userInfo = userInfo;
    }

    public static McpAuthResult success(JwtPayload userInfo) {
        return new McpAuthResult(true, HttpStatus.OK, null, userInfo);
    }

    public static McpAuthResult failure(HttpStatus status, String message) {
        return new McpAuthResult(false, status, message, null);
    }
}
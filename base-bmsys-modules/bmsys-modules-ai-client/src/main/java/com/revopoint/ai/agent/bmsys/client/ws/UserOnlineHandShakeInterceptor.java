/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserOnlineHandShakeInterceptor.java
 *   @brief 用户上线ws握手处理拦截器
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-07-22
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-22   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.ws;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

/**
 * 用户上线ws握手处理拦截器
 *
 * @author zhangjian
 * @date 2025/07/22 14:46
 **/
@Slf4j
@Component
public class UserOnlineHandShakeInterceptor implements HandshakeInterceptor {

    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception {
        // 从请求参数中获取用户token
        String userToken = null;
        if (request instanceof ServletServerHttpRequest) {
            ServletServerHttpRequest servletRequest = (ServletServerHttpRequest) request;
            userToken = servletRequest.getServletRequest().getHeader(WsConstants.TOKEN_HEADER_KEY);
        }

        if (StrUtil.isNotBlank(userToken)) {
            // 将用户token存储到WebSocket会话属性中
            attributes.put(WsConstants.TOKEN_ATTRIBUTE_KEY, userToken);
            log.debug("User token has been added to WebSocket session attributes.");
        } else {
            log.debug("User token is missing or invalid.");
        }
        return true;
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler
            wsHandler, Exception exception) {

    }
}

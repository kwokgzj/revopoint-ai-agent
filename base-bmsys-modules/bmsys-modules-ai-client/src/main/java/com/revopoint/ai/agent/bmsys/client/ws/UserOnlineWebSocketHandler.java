/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserOnlineWebSocketHandler.java
 *   @brief 用户在线WS处理器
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

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;

/**
 * 用户在线WS处理器
 *
 * @author zhangjian
 * @date 2025/07/22 14:55
 **/
@Component
@Slf4j
public class UserOnlineWebSocketHandler extends TextWebSocketHandler {

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Map<String, Object> attributes = session.getAttributes();
        log.info("WebSocket connection established with session ID: {}, 属性：{}", session.getId(), attributes);
        String userToken = (String) attributes.getOrDefault(WsConstants.TOKEN_ATTRIBUTE_KEY, "");
        if (StrUtil.isBlank(userToken)) {
            // 用户token为空，关闭连接
            session.sendMessage(new TextMessage(R.fail("User token is missing or invalid.").toString()));
            session.close(CloseStatus.BAD_DATA);
        } else {
            // 发送欢迎消息
            LoginUser loginUser = LoginHelper.getLoginUser(userToken);
            if (loginUser == null) {
                // 用户未登录或token无效，关闭连接
                session.sendMessage(new TextMessage(R.fail("User not logged in or token is invalid.").toString()));
                session.close(CloseStatus.BAD_DATA);
                return;
            }
            // 成功，保存用户的session
            // 需要检查是否已经存在
            WebSocketSession sessionByUserId = UserWsSessionHolder.getSessionByUserId(loginUser.getUserId());
            if (sessionByUserId != null) {
                // 移除旧的
                UserWsSessionHolder.removeSession(sessionByUserId);
                log.info("Removed existing session for user ID: {}", loginUser.getUserId());
            }
            UserWsSessionHolder.addSession(loginUser.getUserId(), userToken, session);

            session.sendMessage(new TextMessage(R.ok("Connect succeed.", Map.of("userId", loginUser.getUserId())).toString()));
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        log.info("Received message from session ID {}: {}", session.getId(), message.getPayload());

        // 这里可以处理接收到的消息

        // 回复客户端
//        String responseMessage = "Message received: " + message.getPayload();
//        session.sendMessage(new TextMessage(responseMessage));
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        log.info("WebSocket connection closed with session ID: {}, 状态：{}", session.getId(), status);
    }
}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserWsSessionHolder.java
 *   @brief 用户的Websocket存储器
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-07-23
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-23   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.ws;

import jakarta.websocket.CloseReason;
import jakarta.websocket.Session;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;

/**
 * 用户的Websocket存储器
 *
 * @author zhangjian
 * @date 2025/07/23 15:15
 **/
@Slf4j
public class UserWsSessionHolder {

    @NoArgsConstructor
    @Data
    private static class UserSession {
        private String userToken;
        private Long userId;
        private WebSocketSession session;

        public UserSession(Long userId, String userToken, WebSocketSession session) {
            this.userId = userId;
            this.userToken = userToken;
            this.session = session;
        }
    }

    // 全部的会话
    private final static HashSet<UserSession> userSessionSet = new HashSet<>();

    // user-token 和 session快速关联
    private final static HashMap<String, UserSession> userTokenSessionMap = new HashMap<>();

    // user-id 和 session快速关联
    private final static HashMap<Long, UserSession> userIdSessionMap = new HashMap<>();


    /**
     * 添加用户会话到存储器中
     *
     * @param userId
     * @param userToken
     * @param session
     */
    public static void addSession(Long userId, String userToken, WebSocketSession session) {
        UserSession userSession = new UserSession(userId, userToken, session);
        userSessionSet.add(userSession);
        userTokenSessionMap.put(userToken, userSession);
        userIdSessionMap.put(userId, userSession);

        log.info("User session added: userId={}, userToken={}, sessionId={}", userId, userToken, session.getId());
    }

    public static WebSocketSession getSessionByUserToken(String userToken) {
        UserSession userSession = userTokenSessionMap.get(userToken);
        return userSession != null ? userSession.getSession() : null;
    }

    public static WebSocketSession getSessionByUserId(Long userId) {
        UserSession userSession = userIdSessionMap.get(userId);
        return userSession != null ? userSession.getSession() : null;
    }


    public static HashSet<WebSocketSession> getAllSessions() {
        HashSet<WebSocketSession> sessions = new HashSet<>();
        for (UserSession userSession : userSessionSet) {
            sessions.add(userSession.getSession());
        }
        return sessions;
    }

    public static void removeSession(WebSocketSession session) {
        if (session == null) {
            return;
        }
        Optional<UserSession> optionalUserSession = userSessionSet.stream()
                .filter(userSession -> userSession.getSession().equals(session))
                .findFirst();

        if (optionalUserSession.isPresent()) {
            UserSession userSession = optionalUserSession.get();
            userSessionSet.remove(userSession);
            userTokenSessionMap.remove(userSession.getUserToken());
            userIdSessionMap.remove(userSession.getUserId());

            // 关闭WebSocket连接
            try {
                session.close(CloseStatus.POLICY_VIOLATION);
            } catch (IOException e) {
                log.warn("Remove session, close session failed: {}", e.getMessage());
            }

            log.info("User session removed: userId={}, userToken={}, sessionId={}",
                    userSession.getUserId(), userSession.getUserToken(), session.getId());
        } else {
            log.warn("Attempted to remove non-existent session: {}", session.getId());
        }
    }
}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserWsKickoutHelper.java
 *   @brief 在线用户踢下线工具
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

import cn.dev33.satoken.stp.StpUtil;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;

/**
 * 在线用户踢下线工具
 *
 * @author zhangjian
 * @date 2025/07/23 15:32
 **/
@Slf4j
public class UserWsKickoutHelper {

    /**
     * 发送踢用户下线通知和注销token
     *
     * @param userToken
     * @param session
     */
    public static void kickoutUser(String userToken, WebSocketSession session) {
        kickoutUser(userToken, session, "在其他地方登录，当前设备已下线。");
        // 注销用户token
        if (userToken != null && !userToken.isEmpty()) {
            StpUtil.logout(userToken);
            log.info("User {} has been kicked out and token has been invalidated.", userToken);
        }
    }


    /**
     * 发送踢用户下线通知和注销token
     *
     * @param userToken
     * @param session
     */
    public static void kickoutUser(String userToken, WebSocketSession session, String message) {
        if (userToken == null || userToken.isEmpty() || session == null) {
            return; // 无效的用户ID或会话
        }
        try {
            session.sendMessage(new TextMessage(R.fail(R.KICKOUT, message).toString()));
        } catch (IOException e) {
            log.warn("Failed to send kickout message to user {}: {}", userToken, e.getMessage());
        }
        // 关闭连接
        try {
            session.close(CloseStatus.NOT_ACCEPTABLE);
        } catch (IOException e) {
            log.warn("Failed to close session for user {}: {}", userToken, e.getMessage());
        }
    }

}

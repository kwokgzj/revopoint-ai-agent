/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatSessionController.java
 *   @brief 聊天会话控制器
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-07-18
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-18   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.client.domain.chatsession.RenameReq;
import com.revopoint.ai.agent.bmsys.client.domain.chatsession.SaveSessionResp;
import com.revopoint.ai.agent.bmsys.client.domain.chatsession.entity.ChatSession;
import com.revopoint.ai.agent.bmsys.client.service.ChatSessionService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 聊天会话控制器
 *
 * @author zhangjian
 * @date 2025/07/18 15:17
 **/
@Slf4j
@RestController
@RequestMapping("/api/sessions")
public class ChatSessionController {

    @Resource
    ChatSessionService chatSessionService;


    /**
     * 创建或更新对话
     *
     * @param chatSession
     * @return
     */
    @SaCheckLogin
    @PostMapping()
    public R<SaveSessionResp> createOrUpdateSession(@RequestBody ChatSession chatSession) {
        Long userId = LoginHelper.getUserId();
        SaveSessionResp resp;
        if (chatSession.getId() == null) {
            resp = chatSessionService.createSession(chatSession, userId);
        } else {
            resp = chatSessionService.updateSession(chatSession, userId);
        }
        return R.ok(resp);
    }


    /**
     * 重命名会话
     *
     * @param sessionId
     * @param req
     * @return
     */
    @PutMapping("/rename/{sessionId}")
    public R<SaveSessionResp> renameSession(@PathVariable String sessionId, @RequestBody RenameReq req) {
        if (StrUtil.isBlank(req.getTitle())) {
            throw new ServiceException("标题不能为空");
        }
        Long userId = LoginHelper.getUserId();
        SaveSessionResp resp = chatSessionService.renameSession(sessionId, req.getTitle(), userId);
        return R.ok(resp);
    }

    /**
     * 删除会话
     *
     * @param sessionId
     * @return
     */
    @DeleteMapping("/{sessionId}")
    public R<Void> deleteSession(@PathVariable String sessionId) {
        Long userId = LoginHelper.getUserId();
        chatSessionService.deleteSession(sessionId, userId);
        return R.ok();
    }

    /**
     * 获取所有会话
     *
     * @return
     */
    @GetMapping()
    public R<List<ChatSession>> getAllSessions() {
        Long userId = LoginHelper.getUserId();
        List<ChatSession> sessions = chatSessionService.getAllSessions(userId);
        return R.ok(sessions);
    }

}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessageController.java
 *   @brief 对话信息控制器
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-07-21
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-21   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.client.domain.chat.ChatMessageSyncResp;
import com.revopoint.ai.agent.bmsys.client.domain.chat.ChatMessageVo;
import com.revopoint.ai.agent.bmsys.client.service.ChatMessageService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 对话信息控制器
 *
 * @author zhangjian
 * @date 2025/07/21 16:36
 **/
@Slf4j
@RestController
@RequestMapping("/api/messages")
public class ChatMessageController {


    @Resource
    ChatMessageService chatMessageService;

    /**
     * 保存会话的消息记录
     *
     * @param sessionId
     * @param req
     * @return
     */
    @SaCheckLogin
    @PostMapping("/{sessionId}/sync")
    public R<ChatMessageSyncResp> saveChatMessage(
            @PathVariable String sessionId,
            @RequestBody ChatMessageVo req
    ) {
        if (req == null || req.getMessages() == null || req.getMessages().isEmpty()) {
            return R.fail("消息内容不能为空");
        }
        Long userId = LoginHelper.getUserId();

        ChatMessageSyncResp resp = chatMessageService.saveChatMessage(userId, sessionId, req);

        return R.ok(resp);
    }


    /**
     * 获取会话的消息记录
     *
     * @param sessionId
     * @return
     */
    @GetMapping("/{sessionId}")
    public R<ChatMessageVo> getChatMessage(@PathVariable String sessionId) {
        if (StrUtil.isBlank(sessionId)) {
            return R.fail("会话ID不能为空");
        }
        Long userId = LoginHelper.getUserId();

        ChatMessageVo chatMessage = chatMessageService.getChatMessage(userId, sessionId);
        if (chatMessage == null) {
            return R.fail("消息不存在");
        }
        return R.ok(chatMessage);
    }


}

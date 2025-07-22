/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessageService.java
 *   @brief 聊天的消息服务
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


package com.revopoint.ai.agent.bmsys.client.service;

import com.mongodb.client.result.DeleteResult;
import com.revopoint.ai.agent.bmsys.client.domain.chat.ChatMessageSyncResp;
import com.revopoint.ai.agent.bmsys.client.domain.chat.ChatMessageVo;
import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatMessage;
import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatMessageBlock;
import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatSession;
import com.revopoint.ai.agent.bmsys.client.repository.ChatSessionRepository;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * 聊天的消息服务
 *
 * @author zhangjian
 * @date 2025/07/21 16:42
 **/
@Slf4j
@Service
public class ChatMessageService {

    @Resource
    ChatSessionService chatSessionService;

    @Resource
    ChatSessionRepository chatSessionRepository;

    @Resource
    MongoTemplate mongoTemplate;

    /**
     * 保存会话的消息记录
     *
     * @param userId
     * @param sessionId
     * @param req
     * @return
     */
    public ChatMessageSyncResp saveChatMessage(Long userId, String sessionId, ChatMessageVo req) {
        // 校验基本参数
        checkSaveRequest(req);

        // 获取并校验会话
        ChatSession chatSession = chatSessionService.getChatSession(new ObjectId(sessionId), userId);
        chatSession.setVersion(chatSession.getVersion() + 1);
        chatSessionRepository.save(chatSession);

        // 开始保存
        // 把旧的删除
        DeleteResult removeMsgRes = mongoTemplate.remove(Query.query(Criteria.where("sessionId").is(chatSession.getId())), ChatMessage.class);
        log.info("删除旧消息记录，删除数量: {}，会话ID: {}", removeMsgRes.getDeletedCount(), sessionId);
        DeleteResult removeBlockRes = mongoTemplate.remove(Query.query(Criteria.where("sessionId").is(chatSession.getId())), ChatMessageBlock.class);
        log.info("删除旧消息块记录，删除数量: {}，会话ID: {}", removeBlockRes.getDeletedCount(), sessionId);

        // 保存新的消息
        List<ChatMessage> chatMessages = req.getMessages();
        for (int i = 0; i < chatMessages.size(); i++) {
            ChatMessage msg = chatMessages.get(i);
            msg.setIndex(i);
            msg.setSessionId(chatSession.getId());
            msg.setUserId(userId);
        }
        mongoTemplate.insertAll(chatMessages);
        log.info("保存新的消息记录，数量: {}，会话ID: {}", chatMessages.size(), sessionId);

        List<ChatMessageBlock> chatMessageBlocks = req.getMessageBlocks();
        chatMessageBlocks.forEach(block -> {
            block.setSessionId(chatSession.getId());
            block.setUserId(userId);
        });
        mongoTemplate.insertAll(chatMessageBlocks);
        log.info("保存新的消息块记录，数量: {}，会话ID: {}", chatMessageBlocks.size(), sessionId);

        ChatMessageSyncResp resp = new ChatMessageSyncResp();
        resp.setMessageCount(chatMessages.size());
        resp.setBlockCount(chatMessageBlocks.size());
        resp.setSessionVersion(chatSession.getVersion());

        return resp;
    }

    private void checkSaveRequest(ChatMessageVo req) {
        List<ChatMessage> messages = req.getMessages();
        List<ChatMessageBlock> chatMessageBlocks = req.getMessageBlocks();

        if (messages == null || messages.isEmpty()) {
            throw new ServiceException("消息内容不能为空");
        }

        if (chatMessageBlocks == null || chatMessageBlocks.isEmpty()) {
            throw new ServiceException("消息块内容不能为空");
        }

    }

    /**
     * 获取会话的消息记录
     *
     * @param userId    用户ID
     * @param sessionId 会话ID
     * @return ChatMessageVo 包含消息和消息块
     */
    public ChatMessageVo getChatMessage(Long userId, String sessionId) {
        ChatSession chatSession = chatSessionService.getChatSession(new ObjectId(sessionId), userId);
        ChatMessageVo chatMessageVo = new ChatMessageVo();

        // 查找消息记录
        List<ChatMessage> chatMessages = mongoTemplate.find(Query.query(
                Criteria.where("sessionId").is(chatSession.getId())
        ), ChatMessage.class);
        chatMessages.sort(Comparator.comparingInt(ChatMessage::getIndex));
        chatMessageVo.setMessages(chatMessages);
        log.info("获取会话消息记录，数量: {}，会话ID: {}", chatMessages.size(), sessionId);

        // 查找消息块
        List<ChatMessageBlock> chatMessageBlocks = mongoTemplate.find(Query.query(Criteria.where("sessionId").is(chatSession.getId())), ChatMessageBlock.class);
        chatMessageVo.setMessageBlocks(chatMessageBlocks);
        return chatMessageVo;
    }
}

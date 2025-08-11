/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatSessionService.java
 *   @brief 用户对话会话服务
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

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.client.domain.chat.SaveSessionResp;
import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatMessage;
import com.revopoint.ai.agent.bmsys.client.domain.chat.entity.ChatSession;
import com.revopoint.ai.agent.bmsys.client.repository.ChatSessionRepository;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户对话会话服务
 *
 * @author zhangjian
 * @date 2025/07/21 13:20
 **/
@Slf4j
@Service
public class ChatSessionService {

    @Resource
    ChatSessionRepository chatSessionRepository;

    @Resource
    MongoTemplate mongoTemplate;

    /**
     * 创建会话
     *
     * @param chatSession
     * @param userId
     * @return
     */
    public SaveSessionResp createSession(ChatSession chatSession, Long userId) {
        chatSession.setUserId(userId);
        if (chatSession.getCreatedAt() == null) {
            chatSession.setCreatedAt(getCurrentTime());
        }
        if (chatSession.getUpdatedAt() == null) {
            chatSession.setUpdatedAt(getCurrentTime());
        }
        chatSession.setDelFlag(0);
        chatSession.setVersion(0);
        chatSessionRepository.save(chatSession);
        log.info("Created chat session: {}", chatSession.getId());
        SaveSessionResp resp = new SaveSessionResp();
        resp.setSessionId(chatSession.getId().toHexString());
        resp.setVersion(chatSession.getVersion());
        resp.setMessageCount(0);
        return resp;
    }

    private LocalDateTime getCurrentTime() {
        return LocalDateTime.now(ZoneId.of("UTC"));
    }

    /**
     * 更新会话
     *
     * @param chatSession
     * @param userId
     * @return
     */
    public SaveSessionResp updateSession(ChatSession chatSession, Long userId) {
        ChatSession chatSessionDb = getChatSession(chatSession.getId(), userId);
        BeanUtil.copyProperties(chatSession, chatSessionDb, "id", "userId", "delFlag", "version");
        chatSession.setUserId(userId);
        chatSession.setUpdatedAt(getCurrentTime());
        chatSession.setDelFlag(0);
        chatSession.setVersion(chatSessionDb.getVersion() + 1);
        chatSessionRepository.save(chatSession);
        log.info("Update chat session: {}", chatSession.getId());
        SaveSessionResp resp = new SaveSessionResp();
        resp.setSessionId(chatSession.getId().toHexString());
        resp.setVersion(chatSession.getVersion());
        // 统计message数量
        Long messageCount = mongoTemplate.count(Query.query(
                        Criteria
                                .where("sessionId").is(chatSession.getId())
                                .and("delFlag").is(0)
                ), ChatMessage.class
        );
        resp.setMessageCount(messageCount.intValue());
        return resp;
    }

    /**
     * 获取数据库中的会话，并校验用户的权限
     *
     * @param sessionId
     * @param userId
     * @return
     */
    public ChatSession getChatSession(ObjectId sessionId, Long userId) {
        Optional<ChatSession> chatSessionDbOpt = chatSessionRepository.findById(sessionId);
        if (chatSessionDbOpt.isEmpty()) {
            throw new ServiceException("未找到此会话");
        }
        ChatSession chatSessionDb = chatSessionDbOpt.get();

        if (chatSessionDb.getDelFlag() != 0) {
            throw new ServiceException("会话不存在或被删除");
        }
        if (!chatSessionDb.getUserId().equals(userId)) {
            throw new ServiceException("无权操作此会话");
        }
        return chatSessionDb;
    }

    /**
     * 重命名会话
     *
     * @param sessionId
     * @param title
     * @param userId
     * @return
     */
    public SaveSessionResp renameSession(String sessionId, String title, Long userId) {
        ChatSession chatSessionDb = getChatSession(new ObjectId(sessionId), userId);
        chatSessionDb.setTitle(title);
        SaveSessionResp resp = updateSession(chatSessionDb, userId);
        log.info("Renamed chat session: {} to {}", sessionId, title);
        return resp;
    }

    /**
     * 删除会话
     *
     * @param sessionId
     * @param userId
     */
    public void deleteSession(String sessionId, Long userId) {
        ChatSession chatSession = getChatSession(new ObjectId(sessionId), userId);
        chatSession.setDelFlag(1); // 设置为已删除
        chatSession.setUpdatedAt(getCurrentTime());
        chatSession.setVersion(chatSession.getVersion() + 1);
        chatSessionRepository.save(chatSession);
        log.info("Deleted chat session: {}", sessionId);
    }

    /**
     * 获取所有会话
     *
     * @param userId
     * @return
     */
    public List<ChatSession> getAllSessions(Long userId) {
        Collection<ChatSession> chatSessions = mongoTemplate.find(Query.query(
                Criteria.where("userId").is(userId)
                        .and("delFlag").is(0)
                        .and("temp").ne(false)
        ).with(Sort.by(Sort.Direction.DESC, "updatedAt")), ChatSession.class);
        log.info("Retrieved {} chat sessions for user {}", chatSessions.size(), userId);
        return new ArrayList<>(chatSessions);
    }

    /**
     * 获取所有已删除的会话ID
     *
     * @param userId
     * @return
     */
    public Set<String> getDeletedSessionIds(Long userId) {
        Collection<ChatSession> deletedChatSessions = mongoTemplate.find(Query.query(
                Criteria.where("userId").is(userId)
                        .and("delFlag").ne(0)
                        .and("temp").ne(false)
        ), ChatSession.class);

        return deletedChatSessions.stream()
                .map(ChatSession::getId)
                .map(StrUtil::toString)
                .collect(Collectors.toSet());
    }
}

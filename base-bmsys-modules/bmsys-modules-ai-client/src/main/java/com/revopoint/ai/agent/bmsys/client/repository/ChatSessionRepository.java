/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatSessionRepository.java
 *   @brief 对话会话仓库操作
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


package com.revopoint.ai.agent.bmsys.client.repository;

import com.revopoint.ai.agent.bmsys.client.domain.chatsession.entity.ChatSession;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * 对话会话仓库操作
 *
 * @author zhangjian
 * @date 2025/07/18 15:45
 **/
@Repository
public interface ChatSessionRepository extends MongoRepository<ChatSession, ObjectId> {


}

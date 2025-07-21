/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessageRepository.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-07-21
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-21   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.repository;

import com.revopoint.ai.agent.bmsys.client.domain.chatsession.entity.ChatMessage;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author zhangjian
 * @date 2025/07/21 14:12
 **/
@Repository
public interface ChatMessageRepository extends MongoRepository<ChatMessage, ObjectId> {
}

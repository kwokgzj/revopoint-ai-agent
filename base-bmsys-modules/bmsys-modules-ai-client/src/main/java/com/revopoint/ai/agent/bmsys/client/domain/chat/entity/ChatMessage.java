/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessage.java
 *   @brief 会话聊天记录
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


package com.revopoint.ai.agent.bmsys.client.domain.chat.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.IndexDirection;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 会话聊天记录
 *
 * @author zhangjian
 * @date 2025/07/21 14:03
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "chat_messages")
public class ChatMessage {

    /**
     * 主键ID
     */
    @Id
    @JsonIgnore
    @Field("_id")
    private ObjectId mongoId;

    /**
     * 消息ID
     */
    @Indexed(name = "idx_msg_id", direction = IndexDirection.ASCENDING)
    @JsonProperty("id")
    private String msgId;

    /**
     * 如果为AI响应，表示对应的问题ID
     */
    private String askId;

    /**
     * 消息块ID数组(对应chat_messages_blocks集合)
     */
    private List<String> blocks;

    /**
     * 候选列表 blocks[]
     */
    private List<List<String>> candidates;

    /**
     * 当前候选索引
     */
    private Integer currentCandidateIndex;


    /**
     * 消息角色（assistant/user）
     */
    private String role;

    /**
     * 所属会话ID
     */
    @Indexed(name = "idx_session_id", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    private ObjectId sessionId;

    /**
     * 消息状态（如success）
     */
    private String status;


    /**
     * 创建时间
     */
    @Indexed(name = "idx_created_at", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    @Indexed(name = "idx_update_at", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime updatedAt;


    /**
     * 用户ID
     */
    @Field("userId")
    @JsonIgnore
    @Indexed(name = "idx_user_id", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    private Long userId;


    /**
     * 消息的顺序序号
     */
    @JsonIgnore
    @Indexed(name = "idx_index", direction = IndexDirection.ASCENDING)
    private Integer index;

}

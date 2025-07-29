/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatMessageBlock.java
 *   @brief 聊天消息块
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
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.revopoint.ai.agent.bmsys.client.domain.chat.FlexibleContentDeserializer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 聊天消息块
 *
 * @author zhangjian
 * @date 2025/07/21 16:12
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "chat_message_blocks")
@CompoundIndexes({
        @CompoundIndex(name = "messageId_type_idx", def = "{'messageId': 1, 'type': 1}"),
        @CompoundIndex(name = "createdAt_messageId_idx", def = "{'createdAt': -1, 'messageId': 1}")
})
public class ChatMessageBlock {

    @Id
    @JsonIgnore
    @Field("_id")
    private ObjectId mongoId;

    /**
     * 消息块ID
     */
    @Indexed(name = "idx_block_id", direction = org.springframework.data.mongodb.core.index.IndexDirection.ASCENDING)
    @JsonProperty("id")
    private String blockId;


    /**
     * 所属消息ID(对应chat_messages的msgID字段)
     */
    @Indexed
    private String messageId;

    /**
     * 会话ID(对应chat_sessions的ID字段)
     */
    @Indexed
    @JsonIgnore
    private ObjectId sessionId;

    /**
     * 消息块类型（main_text, image, file, tool, citation, thinking, error）
     */
    @Indexed
    private String type;

    /**
     * 块状态
     */
    private String status;
    /**
     * 消息内容
     */
    @JsonDeserialize(using = FlexibleContentDeserializer.class)
    private String content;

    /**
     * 工具名称（type=tool时）
     */
    private String toolName;

    /**
     * 文件内容（type=file/image时）
     */
    private FileInfo file;

    /**
     * 思考时间（type=thinking时）
     */
    @JsonProperty("thinking_millsec")
    private Integer thinkingMillsec;

    /**
     * 图片URL（type=image时）
     */
    private String url;

    /**
     * 搜索结果（type=citation时）
     */
    private Map<String, Object> response;

    /**
     * 错误内容（type=error时）
     */
    private Map<String, Object> error;


    /**
     * 通用元数据
     */
    private Map<String, Object> metadata;

    /**
     * 当前块使用的模型名称
     */
    private String modelDisplayName;

    /**
     * Citation引用id数组（type = main_text)
     */
    private List<Object> citationReferences;

    /**
     * 工具调用内容（type=tool时）
     */
    private ToolInfo toolInfo;

    /**
     * 调用参数（type=tool时）
     */
    private String arguments;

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
     * 当前消息用量
     */
    private ChatModelUsage usage;

    /**
     * 文件内容（type=file/image时）
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FileInfo {
        /**
         * 创建时间
         */
        @JsonProperty("created_at")
        private String createdAt;

        /**
         * 后缀名称
         */
        private String ext;

        /**
         * 外网url
         */
        private String externalFileUrl;

        /**
         * id
         */
        private String id;

        /**
         * 内网url
         */
        private String internalFileUrl;

        /**
         * 名称
         */
        private String name;

        /**
         * 源名称
         */
        @JsonProperty("origin_name")
        private String originName;

        /**
         * 所在路径
         */
        private String path;

        /**
         * 大小
         */
        private String size;

        /**
         * 状态
         */
        private String status;

        /**
         * 类型
         */
        private String type;

        /**
         * 文件数量
         */
        private Integer count;
    }
//
//    /**
//     * 搜索响应内部类
//     */
//    @Data
//    @Builder
//    @NoArgsConstructor
//    @AllArgsConstructor
//    public static class SearchResponse {
//        /**
//         * 搜索参数
//         */
//        private String query;
//
//        /**
//         * 搜索结果数组
//         */
//        private List<SearchResult> result;
//    }
//
//    /**
//     * 搜索结果内部类
//     */
//    @Data
//    @Builder
//    @NoArgsConstructor
//    @AllArgsConstructor
//    public static class SearchResult {
//        /**
//         * 内容
//         */
//        private String content;
//
//        /**
//         * 标题
//         */
//        private String title;
//
//        /**
//         * 链接
//         */
//        private String url;
//    }

    /**
     * 工具信息内部类
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ToolInfo {
        /**
         * 调用参数
         */
        private Map<String, Object> arguments;

        /**
         * 调用结果
         */
        private Map<String, Object> response;

        /**
         * 调用状态
         */
        private String status;

        /**
         * 工具对象
         */
        private Map<String, Object> tool;
    }
}

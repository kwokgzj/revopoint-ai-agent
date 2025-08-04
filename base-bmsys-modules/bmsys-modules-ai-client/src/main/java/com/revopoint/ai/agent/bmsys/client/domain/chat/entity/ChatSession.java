/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatSession.java
 *   @brief 对话会话信息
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


package com.revopoint.ai.agent.bmsys.client.domain.chat.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 对话会话实体类
 * 用于存储AI对话会话的完整信息，包括会话配置、模型参数等
 *
 * @author zhangjian
 * @date 2025/07/18 15:25
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "chat_sessions")
public class ChatSession {

    /**
     * MongoDB主键ID
     */
    @Id
    @JsonProperty("id")
    private ObjectId id;

    /**
     * 会话标题
     * 支持文本搜索和排序查询
     */
    @Field("title")
    private String title;


    /**
     * 系统提示词，用于定义AI助手的角色和行为
     */
    @Field("prompt")
    private String prompt;

    /**
     * 大模型会话参数设置
     */
    @Field("settings")
    private Settings settings;

    /**
     * 大模型配置信息
     */
    @Field("modelId")
    private String modelId;

    /**
     * 是否开启了网络搜索功能
     */
    @Field("enableWebSearch")
    private Boolean enableWebSearch;


    /**
     * 已开启的MCP服务ID列表
     */
    private List<String> enabledMCPs;


    /**
     * 会话版本号
     */
    @Field("version")
    private Integer version;

    /**
     * 会话创建时间
     * 按时间倒序查询最新会话
     */
    @Field("createdAt")
    @Indexed(name = "idx_created_at", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime createdAt;

    /**
     * 会话最后更新时间
     * 按更新时间查询活跃会话
     */
    @Field("updatedAt")
    @Indexed(name = "idx_updated_at", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private LocalDateTime updatedAt;


    /**
     * 删除标识（0-正常，1-用户删除）
     */
    @Field("delFlag")
    @JsonIgnore
    @Indexed(name = "idx_del_flag", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    private Integer delFlag;

    /**
     * 用户ID
     */
    @Field("userId")
    @JsonIgnore
    @Indexed(name = "idx_user_id", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    private Long userId;


    /**
     * 是否为临时会话
     */
    @Field("temp")
    @Indexed(name = "idx_temp", direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    private boolean temp;

    /**
     * 大模型会话参数设置内部类
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Settings {

        /**
         * 温度参数，控制生成文本的随机性和创造性
         * 范围通常为0.0-2.0，值越高越随机
         */
        @Field("temperature")
        private Double temperature;

        /**
         * 上下文数量，控制模型记忆的对话轮数
         */
        @Field("contextCount")
        private Integer contextCount;

        /**
         * 最大令牌数，限制单次生成的最大长度
         * -1表示使用模型默认值
         */
        @Field("maxTokens")
        private Integer maxTokens;

        /**
         * 是否启用流式输出
         * true: 实时返回生成内容，false: 等待完整生成后返回
         */
        @Field("streamOutput")
        private Boolean streamOutput;

        /**
         * Top-P采样参数，控制词汇选择的多样性
         * 范围0.0-1.0，值越小选择越保守
         */
        @Field("topP")
        private Double topP;

        /**
         * 工具使用模式，定义AI如何调用外部工具
         * 如: "function", "auto", "none"
         */
        @Field("toolUseMode")
        private String toolUseMode;

        /**
         * 停止序列列表，遇到这些序列时停止生成
         */
        @Field("stopSequences")
        private List<String> stopSequences;

        /**
         * 存在惩罚参数，减少重复内容的生成
         * 范围通常为-2.0到2.0
         */
        @Field("presencePenalty")
        private Double presencePenalty;

        /**
         * 频率惩罚参数，根据词频调整生成概率
         * 范围通常为-2.0到2.0
         */
        @Field("frequencyPenalty")
        private Double frequencyPenalty;
    }
}
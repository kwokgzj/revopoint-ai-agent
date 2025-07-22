/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ChatModelUsage.java
 *   @brief 大模型用量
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

/**
 * 大模型用量
 *
 * @author zhangjian
 * @date 2025/07/21 14:07
 **/
public class ChatModelUsage {
    /**
     * completion的token数
     */
    private long completionTokens;
    /**
     * completion tokens详细信息
     */
    private CompletionTokensDetails completionTokensDetails;
    /**
     * prompt的token数
     */
    private long promptTokens;
    /**
     * prompt tokens详细信息
     */
    private PromptTokensDetails promptTokensDetails;
    /**
     * 总token数
     */
    private long totalTokens;

    /**
     * completion tokens详细信息
     */
    @lombok.Data
    public static class CompletionTokensDetails {
        /**
         * 接受的预测token数
         */
        private long acceptedPredictionTokens;
        /**
         * 音频token数
         */
        private long audioTokens;
        /**
         * 推理token数
         */
        private long reasoningTokens;
        /**
         * 拒绝的预测token数
         */
        private long rejectedPredictionTokens;
    }

    /**
     * prompt tokens详细信息
     */
    @lombok.Data
    public static class PromptTokensDetails {
        /**
         * 音频token数
         */
        private long audioTokens;
        /**
         * 缓存的token数
         */
        private long cachedTokens;
    }
}

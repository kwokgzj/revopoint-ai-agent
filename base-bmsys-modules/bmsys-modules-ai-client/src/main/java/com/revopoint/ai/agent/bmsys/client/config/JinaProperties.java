/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JinaProperties.java
 *   @brief Jina AI配置属性
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Jina AI配置属性
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Data
@Component
@ConfigurationProperties(prefix = "jina")
public class JinaProperties {

    /**
     * Jina API Key
     */
    private String apiKey = "jina_fb63602192d84b9eaf5e3daeb4bc84d8p2C0SPAr4DbQEYmxWiyri7Hn6u1c";

    /**
     * Jina搜索API地址
     */
    private String searchUrl = "https://s.jina.ai/";


    /**
     * 线程池配置
     */
    private ThreadPool threadPool = new ThreadPool();

    /**
     * 最大响应字符数
     */
    private Integer maxResponseLength = 2000;


    @Data
    public static class ThreadPool {
        /**
         * 核心线程数
         */
        private Integer coreSize = 5;

        /**
         * 最大线程数
         */
        private Integer maxSize = 10;

        /**
         * 队列容量
         */
        private Integer queueCapacity = 500;

        /**
         * 线程名前缀
         */
        private String threadNamePrefix = "jina-search-";

        /**
         * 线程空闲时间（秒）
         */
        private Integer keepAliveSeconds = 60;
    }
}
/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JinaThreadPoolConfig.java
 *   @brief Jina线程池配置
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * Jina线程池配置
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Configuration
@RequiredArgsConstructor
public class JinaThreadPoolConfig {

    private final JinaProperties jinaProperties;

    @Bean("jinaSearchExecutor")
    public Executor jinaSearchExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        JinaProperties.ThreadPool threadPool = jinaProperties.getThreadPool();
        
        executor.setCorePoolSize(threadPool.getCoreSize());
        executor.setMaxPoolSize(threadPool.getMaxSize());
        executor.setQueueCapacity(threadPool.getQueueCapacity());
        executor.setThreadNamePrefix(threadPool.getThreadNamePrefix());
        executor.setKeepAliveSeconds(threadPool.getKeepAliveSeconds());
        
        // 拒绝策略：调用者运行
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        
        // 等待所有任务结束后再关闭线程池
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);
        
        executor.initialize();
        return executor;
    }
}
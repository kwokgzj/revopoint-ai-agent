/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file TraceIdFilter.java
 *   @brief 日志ID生成
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-05-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-05-06   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.common.web.config;

import cn.hutool.core.util.IdUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * 日志ID生成
 *
 * @author zhangjian
 * @date 2025/05/06 16:21
 **/
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TraceIdFilter extends OncePerRequestFilter {

    public static final String TRACE_ID = "traceId";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            // 检查请求头中是否已经有traceId（微服务间调用可能会传递）
            String traceId = request.getHeader(TRACE_ID);
            if (traceId == null || traceId.isEmpty()) {
                // 生成新的traceId
                traceId = IdUtil.getSnowflakeNextIdStr();
            }

            // 存储到MDC中
            MDC.put(TRACE_ID, traceId);

            // 可选：将traceId添加到响应头中
            response.addHeader("X-Revopoint-" + TRACE_ID, traceId);

            filterChain.doFilter(request, response);
        } finally {
            // 清除MDC中的数据，防止内存泄漏
            MDC.remove(TRACE_ID);
        }
    }
}

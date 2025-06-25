/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JinaNetworkSearchService.java
 *   @brief Jina联网搜索服务实现
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.revopoint.ai.agent.bmsys.client.config.JinaProperties;
import com.revopoint.ai.agent.bmsys.client.domain.search.SearchRequest;
import com.revopoint.ai.agent.bmsys.client.domain.search.SearchResult;
import com.revopoint.ai.agent.bmsys.client.domain.search.jina.JinaSearchRequest;
import com.revopoint.ai.agent.bmsys.client.domain.search.jina.JinaSearchResponse;
import com.revopoint.ai.agent.bmsys.client.service.NetworkSearchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/**
 * Jina联网搜索服务实现
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class JinaNetworkSearchService implements NetworkSearchService {

    private final JinaProperties jinaProperties;
    private final Executor jinaSearchExecutor;
    private final RestTemplate restTemplate;

    @Override
    public List<SearchResult> search(SearchRequest request) {
        try {
            log.info("开始执行搜索，关键词数量: {}", request.getQuery().size());

            // 并行执行搜索任务
            List<CompletableFuture<List<SearchResult>>> futures =
                    request.getQuery().stream()
                            .map(query -> CompletableFuture.supplyAsync(() ->
                                    searchSingleQuery(query, request), jinaSearchExecutor))
                            .collect(Collectors.toList());

            // 等待所有任务完成并汇总结果
            List<SearchResult> allResults = new ArrayList<>();
            for (CompletableFuture<List<SearchResult>> future : futures) {
                try {
                    List<SearchResult> results = future.get();
                    if (results != null) {
                        allResults.addAll(results);
                    }
                } catch (Exception e) {
                    log.error("获取搜索结果失败", e);
                }
            }

            log.info("搜索完成，总结果数: {}", allResults.size());

            // 构建最终的搜索结果
            return allResults;

        } catch (Exception e) {
            log.error("搜索执行失败", e);
            throw new RuntimeException("搜索执行失败: " + e.getMessage(), e);
        }
    }

    /**
     * 执行单个查询的搜索
     */
    private List<SearchResult> searchSingleQuery(String query, SearchRequest request) {
        try {
            log.info("执行单个查询搜索: {}", query);

            // 构建Jina搜索请求
            JinaSearchRequest jinaRequest = JinaSearchRequest.builder()
                    .query(query)
                    .maxResults(request.getMaxResults())
//                    .language(jinaProperties.getDefaultLanguage())
//                    .country(jinaProperties.getDefaultCountry())
                    .build();

            // 构建HTTP请求头
            HttpHeaders headers = buildHttpHeaders(request);
            HttpEntity<JinaSearchRequest> entity = new HttpEntity<>(jinaRequest, headers);

            // 发送请求
            ResponseEntity<JinaSearchResponse> response = restTemplate.exchange(
                    jinaProperties.getSearchUrl(),
                    HttpMethod.POST,
                    entity,
                    JinaSearchResponse.class
            );

            // 处理响应
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                log.info("Jina关键词搜索完成：{}, 返回结果数: {}", query, response.getBody().getData().size());
                return convertToSearchResults(response.getBody(), request);
            } else {
                log.warn("Jina搜索返回异常状态: {}", response.getStatusCode());
                return new ArrayList<>();
            }

        } catch (Exception e) {
            log.error("单个查询搜索失败: {}", query, e);
            return new ArrayList<>();
        }
    }

    /**
     * 构建HTTP请求头
     */
    private HttpHeaders buildHttpHeaders(SearchRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + jinaProperties.getApiKey());
        headers.set("Accept", "application/json");
        headers.set("X-Timeout", "5");
        headers.set("X-With-Favicons", "true");
        headers.set("X-Retain-Images", "none");

        // 根据includeRawContent设置返回格式
        if ("text".equals(request.getIncludeRawContent())) {
            headers.set("X-Return-Format", "text");
        }

        // 设置favicon
        headers.set("X-With-Favicons", "true");

        log.debug("构建HTTP请求头: {}", headers);
        return headers;
    }

    /**
     * 转换Jina响应为标准搜索结果
     */
    private List<SearchResult> convertToSearchResults(
            JinaSearchResponse jinaResponse, SearchRequest request) {

        if (jinaResponse.getData() == null) {
            return new ArrayList<>();
        }

        Integer maxContentLength = parseMaxContentLength(request.getMaxContentLength());

        return jinaResponse.getData().stream()
                .map(item -> {
                    String fullContent = item.getText();

                    // 处理最大响应字符限制
                    if (fullContent != null && fullContent.length() > maxContentLength) {
                        fullContent = fullContent.substring(0, maxContentLength);
                        log.debug("内容被截断，原长度: {}, 截断后长度: {}",
                                item.getContent().length(), maxContentLength);
                    }

                    return SearchResult.builder()
                            .title(item.getTitle())
                            .url(item.getUrl())
                            .snippet(item.getDescription())
                            .fullContent("none".equals(request.getIncludeRawContent()) ? null : fullContent)
                            .sourceIcon(item.getFavicon())
                            .build();
                })
                .collect(Collectors.toList());
    }

    /**
     * 解析最大内容长度
     */
    private Integer parseMaxContentLength(String maxContentLength) {
        try {
            int length = Integer.parseInt(maxContentLength);
            // 使用配置的最大响应长度作为上限
            return Math.min(length, jinaProperties.getMaxResponseLength());
        } catch (NumberFormatException e) {
            log.warn("解析maxContentLength失败，使用默认值: {}", maxContentLength);
            return 2000;
        }
    }
}
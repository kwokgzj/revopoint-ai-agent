/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file NetworkSearchController.java
 *   @brief 联网搜索相关接口
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.revopoint.ai.agent.bmsys.client.domain.search.SearchRequest;
import com.revopoint.ai.agent.bmsys.client.domain.search.SearchResult;
import com.revopoint.ai.agent.bmsys.client.service.NetworkSearchService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

/**
 * 联网搜索相关接口
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class NetworkSearchController {

    private final NetworkSearchService networkSearchService;

    /**
     * 网络搜索
     *
     * @param request 搜索请求
     * @return 搜索结果
     */
    @SaIgnore
    @PostMapping("/search")
    public R<Collection<SearchResult>> search(@Valid @RequestBody SearchRequest request) {
        log.info("收到搜索请求，关键词: {}", request.getQuery());
        Collection<SearchResult> search = networkSearchService.search(request);
        log.info("搜索结果数量: {}", search.size());
        return R.ok(search);

    }
}
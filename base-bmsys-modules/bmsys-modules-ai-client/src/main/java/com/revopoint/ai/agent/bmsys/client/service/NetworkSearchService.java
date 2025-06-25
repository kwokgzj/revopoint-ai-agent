/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file NetworkSearchService.java
 *   @brief 联网搜索服务接口
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.service;


import com.revopoint.ai.agent.bmsys.client.domain.search.SearchRequest;
import com.revopoint.ai.agent.bmsys.client.domain.search.SearchResult;

import java.util.List;

/**
 * 联网搜索服务接口
 *
 * @author zhangjian
 * @date 2025/06/25
 */
public interface NetworkSearchService {

    /**
     * 执行搜索
     *
     * @param request 搜索请求
     * @return 搜索结果
     */
    List<SearchResult> search(SearchRequest request);
}
/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file SearchResponse.java
 *   @brief 搜索响应实体
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.domain.search;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 搜索响应实体
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResult {


    /**
     * 网页标题
     */
    private String title;

    /**
     * 链接
     */
    private String url;

    /**
     * 摘要内容
     */
    private String snippet;

    /**
     * 全文内容
     */
    private String fullContent;

    /**
     * 来源页的icon
     */
    private String sourceIcon;

}
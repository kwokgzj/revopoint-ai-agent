/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JinaSearchRequest.java
 *   @brief Jina搜索请求实体
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.domain.search.jina;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

/**
 * Jina搜索请求实体
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Data
@Builder
public class JinaSearchRequest {

    /**
     * 搜索查询
     */
    @JsonProperty("q")
    private String query;

    /**
     * 国家代码
     */
    @JsonProperty("gl")
    private String country;

    /**
     * 语言代码
     */
    @JsonProperty("hl")
    private String language;

    /**
     * 最大结果数
     */
    @JsonProperty("num")
    private Integer maxResults;

    /**
     * 分页偏移
     */
    @JsonProperty("page")
    private Integer page;
}
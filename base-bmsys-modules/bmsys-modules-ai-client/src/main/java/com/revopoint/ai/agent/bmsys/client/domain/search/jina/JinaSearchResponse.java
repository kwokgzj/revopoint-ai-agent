/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JinaSearchResponse.java
 *   @brief Jina搜索响应实体
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.domain.search.jina;

import lombok.Data;

import java.util.List;

/**
 * Jina搜索响应实体
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Data
public class JinaSearchResponse {

    private Integer code;
    private Integer status;
    private List<JinaSearchItem> data;

    @Data
    public static class JinaSearchItem {
        private String title;
        private String description;
        private String url;
        private String content;
        private String text;
        private String favicon;
        private Usage usage;
    }

    @Data
    public static class Usage {
        private Integer tokens;
    }
}
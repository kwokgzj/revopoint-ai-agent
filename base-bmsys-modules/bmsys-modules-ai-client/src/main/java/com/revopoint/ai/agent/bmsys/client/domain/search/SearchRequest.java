/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file SearchRequest.java
 *   @brief 搜索请求实体
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-25
 *
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.client.domain.search;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * 搜索请求实体
 *
 * @author zhangjian
 * @date 2025/06/25
 */
@Data
public class SearchRequest {

    /**
     * 搜索关键词列表，1-10个
     */
    @NotEmpty(message = "搜索关键词不能为空")
    @Size(min = 1, max = 10, message = "搜索关键词数量必须在1-10个之间")
    private List<String> query;

    /**
     * 最大返回条数，默认每个关键词10条
     */
    @Min(value = 1, message = "最大返回条数不能小于1")
    @Max(value = 100, message = "最大返回条数不能大于100")
    private Integer maxResults = 10;

    /**
     * 每条结果最大的文本长度，默认2000
     */
    private String maxContentLength = "2000";

    /**
     * 网页内容抓取类型：text-纯文本(默认)，none-不需要
     */
    private String includeRawContent = "text";
}
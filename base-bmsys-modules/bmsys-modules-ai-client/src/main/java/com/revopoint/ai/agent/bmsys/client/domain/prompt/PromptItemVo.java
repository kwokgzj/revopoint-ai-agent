/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file PromptItemVo.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-08-06   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.domain.prompt;

import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * @author zhangjian
 * @date 2025/08/06 17:10
 **/
@Data
public class PromptItemVo implements Serializable {


    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 提示词ID，ID编号
     */
    @ExcelProperty(value = "提示词ID，ID编号")
    private Long id;

    /**
     * 提示词标题
     */
    @ExcelProperty(value = "提示词标题")
    private String title;

    /**
     * 描述
     */
    @ExcelProperty(value = "描述")
    private String description;

    /**
     * 提示词内容
     */
    @ExcelProperty(value = "提示词内容")
    private String systemPrompt;

    /**
     * 推荐模型ID
     */
    @ExcelProperty(value = "推荐模型ID")
    private String model;

    /**
     * 推荐温度值
     */
    @ExcelProperty(value = "推荐温度值")
    private BigDecimal temperature;

    /**
     * topP参数
     */
    @ExcelProperty(value = "topP参数")
    private BigDecimal topP;

    /**
     * 频率惩罚
     */
    @ExcelProperty(value = "频率惩罚")
    private BigDecimal frequencyPenalty;

    /**
     * 存在惩罚
     */
    @ExcelProperty(value = "存在惩罚")
    private BigDecimal presencePenalty;

    /**
     * 是否开启联网搜索,N-否，Y-是
     */
    @ExcelProperty(value = "是否开启联网搜索")
    private String searchMode;

    /**
     * mcp服务ID数组
     */
    @ExcelProperty(value = "mcp服务ID数组")
    private List<String> mcpServers;

    /**
     * 排序，越小越靠前
     */
    @ExcelProperty(value = "排序，越小越靠前")
    private Long sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    @ExcelProperty(value = "状态，N-正常，D-禁用")
    private String status;

    /**
     * 关联的标签列表
     */
    private List<PromptTagVo> tags;

}

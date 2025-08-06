package com.revopoint.ai.agent.bmsys.prompt.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;
import java.io.Serializable;

/**
 * 提示词模版对象 prompt_template
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Data
@TableName("prompt_template")
public class PromptTemplate implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 提示词ID，ID编号
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 提示词标题
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 提示词内容
     */
    private String systemPrompt;

    /**
     * 推荐模型ID
     */
    private String model;

    /**
     * 推荐温度值
     */
    private BigDecimal temperature;

    /**
     * topP参数
     */
    private BigDecimal topP;

    /**
     * 频率惩罚
     */
    private BigDecimal frequencyPenalty;

    /**
     * 存在惩罚
     */
    private BigDecimal presencePenalty;

    /**
     * 是否开启联网搜索,是否开启联网搜索,N-否，Y-是
     */
    private String searchMode;

    /**
     * mcp服务ID数组,逗号分割
     */
    private String mcpServers;

    /**
     * 排序，越小越靠前
     */
    private Long sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    private String status;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}

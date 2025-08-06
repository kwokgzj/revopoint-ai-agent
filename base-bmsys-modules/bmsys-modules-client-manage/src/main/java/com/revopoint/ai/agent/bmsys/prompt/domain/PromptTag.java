package com.revopoint.ai.agent.bmsys.prompt.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

import java.io.Serial;
import java.io.Serializable;

/**
 * 提示词标签管理对象 prompt_tag
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Data
@TableName("prompt_tag")
public class PromptTag implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 标签ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 标签名称
     */
    private String tagName;

    /**
     * 排序值，越小越靠前
     */
    private Integer sortOrder;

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

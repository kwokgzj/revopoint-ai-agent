package com.revopoint.ai.agent.bmsys.client.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

import java.io.Serial;

/**
 * 模型管理对象 model
 *
 * @author yyc
 * @date 2025-06-23
 */
@Data
@TableName("model")
public class Model implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 模型名称（唯一标识），格式: 厂商-模型名-版本
     */
    private String name;

    /**
     * 模型显示名称
     */
    private String displayName;

    /**
     * 模型图标URL地址
     */
    private String icon;

    /**
     * 模型功能描述
     */
    private String description;

    /**
     * 上下文窗口大小（单位：tokens）
     */
    private Integer contextSize;

    /**
     * 模型类型: text/text2img/multimodal/embedding
     */
    private String type;
    private String abilities;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;


}

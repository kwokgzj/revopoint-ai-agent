package com.revopoint.ai.agent.bmsys.llmmodel.model;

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
@TableName("llm_model")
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
     * 模型类型: chat-聊天模型，embeddings-嵌入模型,speech-文转语音输出,reranker-重排序
     */
    private String type;

    /**
     * 模型能力列表: functionCall-方法调用,reasoning-推理模型,vision-视觉模型
     */
    private String abilities;

    /**
     * 排序号，越小越靠前
     */
    private Integer sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    private String status;


    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;


}

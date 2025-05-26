package com.revopoint.ai.agent.bmsys.agent.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 智能体APP管理对象 dify_app
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Data
@TableName("dify_app")
public class DifyApp implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 智能体ID
     */
    private String appId;

    /**
     * 聊天页面Code
     */
    private String appCode;

    /**
     * 工作空间ID
     */
    private String workspace;

    /**
     * 智能体名称
     */
    private String title;

    /**
     * 智能体描述
     */
    private String description;

    /**
     * 智能体类型
     */
    private String mode;

    /**
     * 智能体状态，N-正常，D-禁用
     */
    private String status;

    /**
     * 更新时间
     */
    private Date updatedTime;

    /**
     * 创建时间
     */
    private Date createTime;



}

package com.revopoint.ai.agent.bmsys.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体权限对象 dify_app_privilege
 *
 * @author Jian Zhang
 * @date 2025-04-01
 */
@Data
@TableName("dify_app_privilege")
public class DifyAppPrivilege implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * dify_app的主键
     */
    @TableId(value = "app_id")
    private Long appId;

    /**
     * 实体ID，部门ID或个人ID
     */
    private Long entityId;

    /**
     * 实体类型，D-部门，P-个人
     */
    private String entityType;

    /**
     * 智能体的code,便于查询
     */
    private String appCode;

}

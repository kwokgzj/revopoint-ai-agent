package com.revopoint.ai.agent.bmsys.agent.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体权限对象 app_privilege
 *
 * @author Jian Zhang
 * @date 2025-04-01
 */
@Data
@TableName("app_privilege")
public class AppPrivilege implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 实体ID，部门ID或个人ID
     */
    private Long entityId;

    /**
     * 实体类型，D-部门，P-个人
     */
    private String entityType;

    /**
     * 智能体ID,dify或agentapp的appId
     */
    private String appCode;

    /**
     * 智能体类型，dify-dify,agent-通用agent
     */
    private String type;

}

package com.revopoint.ai.agent.bmsys.agent.domain.bo;

import lombok.Data;

import java.util.List;

@Data
public class BatchAuthBo {
    /**
     * 智能体ID列表
     */
    private List<Long> agentIds;

    /**
     * 部门权限ID列表
     */
    private List<Long> departmentPrivileges;

    /**
     * 个人权限ID列表
     */
    private List<Long> personalPrivileges;
}
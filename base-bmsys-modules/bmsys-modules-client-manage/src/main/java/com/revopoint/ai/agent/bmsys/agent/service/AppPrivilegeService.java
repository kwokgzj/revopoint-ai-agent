package com.revopoint.ai.agent.bmsys.agent.service;

import com.revopoint.ai.agent.bmsys.agent.domain.AppPrivilege;

import java.util.Collection;
import java.util.List;

/**
 * 智能体权限Service接口
 *
 * @author Jian Zhang
 * @date 2025-04-01
 */
public interface AppPrivilegeService {

    public static String APP_TYPE_DIFY = "dify";
    public static String APP_TYPE_AGENT = "agent";
    public static String APP_TYPE_MCP = "mcp";
    // 提示词
    public static String APP_TYPE_PROMPT = "prompt";



    // 权限控制
    public static final String HAS_PRIVILEGE = "Y";
    public static final String NO_PRIVILEGE = "N";
    /**
     * 查询智能体所有权限
     *
     * @param appCode 智能体编码
     * @return
     */
    List<AppPrivilege> queryAllPriv(String appCode);

    /**
     * 查询智能体部门权限
     *
     * @param appCode 智能体编码
     * @return 部门ID列表
     */
    Collection<Long> queryDepartmentPriv(String appCode);

    /**
     * 查询智能体个人权限
     *
     * @param appCode 智能体编码
     * @return 个人ID列表
     */
    Collection<Long> queryUserPriv(String appCode);

    /**
     * 更新智能体权限
     *
     * @param appCode              智能体编码
     * @param departmentPrivileges 部门权限
     * @param personalPrivileges   个人权限
     * @param appType              APP类型
     * @return
     */
    boolean updatePrivileges(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges,
            String appType);

    /**
     * 批量删除智能体权限（通过dify app的code）
     *
     * @param toDeleteIds
     */
    void deletePrivilegesByAppCode(List<String> toDeleteIds);
}

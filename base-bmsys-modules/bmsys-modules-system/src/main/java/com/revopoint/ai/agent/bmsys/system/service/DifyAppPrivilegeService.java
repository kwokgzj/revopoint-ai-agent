package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.system.domain.DifyAppPrivilege;

import java.util.Collection;
import java.util.List;

/**
 * 智能体权限Service接口
 *
 * @author Jian Zhang
 * @date 2025-04-01
 */
public interface DifyAppPrivilegeService {

    /**
     * 查询智能体所有权限
     *
     * @param appCode 智能体编码
     * @return
     */
    List<DifyAppPrivilege> queryAllPriv(String appCode);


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
     * @return
     */
    boolean updatePrivileges(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges);
}

package com.revopoint.ai.agent.bmsys.agent.service;

import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;

import java.util.Collection;

/**
 * 通用授权管理服务接口
 * 
 * @author Jian Zhang
 * @date 2025-01-16
 */
public interface BaseAuthorizationService<T> {

    /**
     * 查询应用的授权信息
     * 
     * @param appId 应用ID
     * @return 应用信息包含权限
     */
    T queryAuthorizationInfo(Long appId);

    /**
     * 查询应用的部门权限
     * 
     * @param appCode 应用编码
     * @return 部门权限ID列表
     */
    Collection<Long> queryDepartmentPrivileges(String appCode);

    /**
     * 查询应用的个人权限
     * 
     * @param appCode 应用编码
     * @return 个人权限ID列表
     */
    Collection<Long> queryPersonalPrivileges(String appCode);

    /**
     * 单个应用授权
     * 
     * @param appCode              应用编码
     * @param departmentPrivileges 部门权限ID列表
     * @param personalPrivileges   个人权限ID列表
     * @return 是否成功
     */
    boolean updateAuthorization(String appCode, Collection<Long> departmentPrivileges,
            Collection<Long> personalPrivileges);

    /**
     * 批量应用授权
     * 
     * @param batchAuthBo 批量授权参数
     * @return 是否成功
     */
    boolean batchAuthorization(BatchAuthBo batchAuthBo);

    /**
     * 获取应用类型标识
     * 
     * @return 应用类型
     */
    String getAppType();
}
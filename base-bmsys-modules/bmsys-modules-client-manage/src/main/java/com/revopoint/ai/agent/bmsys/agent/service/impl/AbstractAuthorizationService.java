package com.revopoint.ai.agent.bmsys.agent.service.impl;

import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.agent.service.BaseAuthorizationService;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collection;
import java.util.List;

/**
 * 抽象授权服务实现类
 * 提供通用的授权逻辑实现
 * 
 * @author Jian Zhang
 * @date 2025-01-16
 */
@Slf4j
public abstract class AbstractAuthorizationService<T> implements BaseAuthorizationService<T> {

    @Autowired
    protected AppPrivilegeService appPrivilegeService;

    /**
     * 查询应用的部门权限
     * 
     * @param appCode 应用编码
     * @return 部门权限ID列表
     */
    @Override
    public Collection<Long> queryDepartmentPrivileges(String appCode) {
        return appPrivilegeService.queryDepartmentPriv(appCode);
    }

    /**
     * 查询应用的个人权限
     * 
     * @param appCode 应用编码
     * @return 个人权限ID列表
     */
    @Override
    public Collection<Long> queryPersonalPrivileges(String appCode) {
        return appPrivilegeService.queryUserPriv(appCode);
    }

    /**
     * 单个应用授权
     * 
     * @param appCode              应用编码
     * @param departmentPrivileges 部门权限ID列表
     * @param personalPrivileges   个人权限ID列表
     * @return 是否成功
     */
    @Override
    public boolean updateAuthorization(String appCode, Collection<Long> departmentPrivileges,
            Collection<Long> personalPrivileges) {
        log.info("更新应用授权: appCode={}, departmentPrivileges={}, personalPrivileges={}",
                appCode, departmentPrivileges, personalPrivileges);

        return appPrivilegeService.updatePrivileges(
                appCode,
                departmentPrivileges,
                personalPrivileges,
                getAppType());
    }

    /**
     * 批量应用授权
     * 
     * @param batchAuthBo 批量授权参数
     * @return 是否成功
     */
    @Override
    public boolean batchAuthorization(BatchAuthBo batchAuthBo) {
        if (batchAuthBo.getAgentIds() == null || batchAuthBo.getAgentIds().isEmpty()) {
            throw new ServiceException("请选择需要授权的应用");
        }

        log.info("批量授权应用: agentIds={}, departmentPrivileges={}, personalPrivileges={}",
                batchAuthBo.getAgentIds(), batchAuthBo.getDepartmentPrivileges(), batchAuthBo.getPersonalPrivileges());

        // 获取应用信息
        List<String> appCodes = getAppCodesByIds(batchAuthBo.getAgentIds());
        if (appCodes.isEmpty()) {
            throw new ServiceException("未找到指定的应用");
        }

        // 批量更新权限
        for (String appCode : appCodes) {
            appPrivilegeService.updatePrivileges(
                    appCode,
                    batchAuthBo.getDepartmentPrivileges(),
                    batchAuthBo.getPersonalPrivileges(),
                    getAppType());
        }

        return true;
    }

    /**
     * 根据应用ID列表获取应用编码列表
     * 子类需要实现此方法
     * 
     * @param appIds 应用ID列表
     * @return 应用编码列表
     */
    protected abstract List<String> getAppCodesByIds(List<Long> appIds);
}
package com.revopoint.ai.agent.bmsys.agent.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.revopoint.ai.agent.bmsys.agent.domain.AppPrivilege;
import com.revopoint.ai.agent.bmsys.agent.mapper.AppPrivilegeMapper;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 智能体权限Service业务层处理
 *
 * @author Jian Zhang
 * @date 2025-04-01
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class AppPrivilegeServiceImpl implements AppPrivilegeService {

    private final AppPrivilegeMapper baseMapper;


    /**
     * 查询智能体所有权限
     *
     * @param appCode 智能体编码
     * @return
     */
    @Override
    public List<AppPrivilege> queryAllPriv(String appCode) {
        return baseMapper.selectList(
                new LambdaQueryWrapper<AppPrivilege>().eq(AppPrivilege::getAppCode, appCode)
        );
    }

    /**
     * 查询智能体部门权限
     *
     * @param appCode 智能体编码
     * @return 部门ID列表
     */
    @Override
    public Collection<Long> queryDepartmentPriv(String appCode) {
        return baseMapper.selectList(
                        new LambdaQueryWrapper<AppPrivilege>()
                                .eq(AppPrivilege::getAppCode, appCode)
                                .eq(AppPrivilege::getEntityType, "D")
                ).stream()
                .map(AppPrivilege::getEntityId)
                .collect(Collectors.toSet());
    }

    /**
     * 查询智能体个人权限
     *
     * @param appCode 智能体编码
     * @return 个人ID列表
     */
    @Override
    public Collection<Long> queryUserPriv(String appCode) {
        return baseMapper.selectList(
                        new LambdaQueryWrapper<AppPrivilege>()
                                .eq(AppPrivilege::getAppCode, appCode)
                                .eq(AppPrivilege::getEntityType, "P")
                ).stream()
                .map(AppPrivilege::getEntityId)
                .collect(Collectors.toSet());
    }

    /**
     * 更新智能体权限
     *
     * @param appCode              智能体编码
     * @param departmentPrivileges 部门权限
     * @param personalPrivileges   个人权限
     * @param appType
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePrivileges(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges, String appType) {
        // 首先删除原有权限
        baseMapper.delete(
                new LambdaQueryWrapper<AppPrivilege>()
                        .eq(AppPrivilege::getAppCode, appCode)
        );

        ArrayList<AppPrivilege> appPrivileges = new ArrayList<>();
        // 保存新的权限
        if (departmentPrivileges != null && !departmentPrivileges.isEmpty()) {
            departmentPrivileges.forEach(departmentId -> {
                AppPrivilege privilege = new AppPrivilege();
                privilege.setAppCode(appCode);
                privilege.setEntityType("D");
                privilege.setEntityId(departmentId);
                privilege.setType(appType);
                appPrivileges.add(privilege);
            });
        }

        if (personalPrivileges != null && !personalPrivileges.isEmpty()) {
            personalPrivileges.forEach(userId -> {
                AppPrivilege privilege = new AppPrivilege();
                privilege.setAppCode(appCode);
                privilege.setEntityType("P");
                privilege.setEntityId(userId);
                privilege.setType(appType);
                appPrivileges.add(privilege);
            });
        }

        // 如果没有权限，说明是取消所有授权
        if (CollUtil.isEmpty(departmentPrivileges) && CollUtil.isEmpty(personalPrivileges)) {
            return true;
        }

        boolean insertBatch = baseMapper.insertBatch(appPrivileges);
        log.info("更新智能体权限成功, appCode: {}, departmentPrivileges: {}, personalPrivileges: {}", appCode, departmentPrivileges, personalPrivileges);

        return insertBatch;
    }

    /**
     * 批量删除智能体权限（通过dify app的主键）
     *
     * @param toDeleteIds
     */
    @Override
    public void deletePrivilegesByAppCode(List<String> toDeleteIds) {
        baseMapper.delete(
                new LambdaQueryWrapper<AppPrivilege>()
                        .in(AppPrivilege::getAppCode, toDeleteIds)
        );
    }
}

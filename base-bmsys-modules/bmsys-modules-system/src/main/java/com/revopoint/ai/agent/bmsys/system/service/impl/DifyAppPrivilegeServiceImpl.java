package com.revopoint.ai.agent.bmsys.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.revopoint.ai.agent.bmsys.system.domain.DifyAppPrivilege;
import com.revopoint.ai.agent.bmsys.system.mapper.DifyAppPrivilegeMapper;
import com.revopoint.ai.agent.bmsys.system.service.DifyAppPrivilegeService;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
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
public class DifyAppPrivilegeServiceImpl implements DifyAppPrivilegeService {

    private final DifyAppPrivilegeMapper baseMapper;


    /**
     * 查询智能体所有权限
     *
     * @param appCode 智能体编码
     * @return
     */
    @Override
    public List<DifyAppPrivilege> queryAllPriv(String appCode) {
        return baseMapper.selectList(
                new LambdaQueryWrapper<DifyAppPrivilege>().eq(DifyAppPrivilege::getAppCode, appCode)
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
                        new LambdaQueryWrapper<DifyAppPrivilege>()
                                .eq(DifyAppPrivilege::getAppCode, appCode)
                                .eq(DifyAppPrivilege::getEntityType, "D")
                ).stream()
                .map(DifyAppPrivilege::getEntityId)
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
                        new LambdaQueryWrapper<DifyAppPrivilege>()
                                .eq(DifyAppPrivilege::getAppCode, appCode)
                                .eq(DifyAppPrivilege::getEntityType, "P")
                ).stream()
                .map(DifyAppPrivilege::getEntityId)
                .collect(Collectors.toSet());
    }

    /**
     * 更新智能体权限
     *
     * @param appCode              智能体编码
     * @param departmentPrivileges 部门权限
     * @param personalPrivileges   个人权限
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePrivileges(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges) {
        // 首先删除原有权限
        baseMapper.delete(
                new LambdaQueryWrapper<DifyAppPrivilege>()
                        .eq(DifyAppPrivilege::getAppCode, appCode)
        );

        ArrayList<DifyAppPrivilege> difyAppPrivileges = new ArrayList<>();
        // 保存新的权限
        if (departmentPrivileges != null && !departmentPrivileges.isEmpty()) {
            departmentPrivileges.forEach(departmentId -> {
                DifyAppPrivilege privilege = new DifyAppPrivilege();
                privilege.setAppCode(appCode);
                privilege.setEntityType("D");
                privilege.setEntityId(departmentId);
                difyAppPrivileges.add(privilege);
            });
        }

        if (personalPrivileges != null && !personalPrivileges.isEmpty()) {
            personalPrivileges.forEach(userId -> {
                DifyAppPrivilege privilege = new DifyAppPrivilege();
                privilege.setAppCode(appCode);
                privilege.setEntityType("P");
                privilege.setEntityId(userId);
                difyAppPrivileges.add(privilege);
            });
        }

        boolean insertBatch = baseMapper.insertBatch(difyAppPrivileges);
        log.info("更新智能体权限成功, appCode: {}, departmentPrivileges: {}, personalPrivileges: {}", appCode, departmentPrivileges, personalPrivileges);

        return insertBatch;
    }
}

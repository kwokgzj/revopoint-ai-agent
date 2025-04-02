package com.revopoint.ai.agent.bmsys.system.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.domain.SysDept;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysDeptVo;
import com.revopoint.ai.agent.bmsys.system.service.DifyAppPrivilegeService;
import com.revopoint.ai.agent.bmsys.system.service.ISysDeptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Dify应用权限校验工具类
 * 优化部门权限查询逻辑，减少数据库查询次数
 */
@Component
@RequiredArgsConstructor
public class DifyAppPrivilegeUtils {

    private final DifyAppPrivilegeService difyAppPrivilegeService;
    private final ISysDeptService sysDeptService;

    /**
     * 校验用户是否有权限使用智能体
     * 优化逻辑：先检查个人权限，再一次性获取部门信息进行权限判断
     *
     * @param userId  用户ID
     * @param deptIds 用户所在部门ID列表
     * @param appCode 智能体编码
     * @return 是否有权限
     */
    public boolean checkUserPrivilege(Long userId, String deptIds, String appCode) {
        // 参数校验
        if (StrUtil.isBlank(appCode)) {
            throw new ServiceException("智能体编码不能为空");
        }

        if (LoginHelper.isSuperAdmin()) {
            return true;
        }

        // 1. 优先检查个人权限（因为个人权限查询更轻量）
        Collection<Long> personalPrivs = difyAppPrivilegeService.queryUserPriv(appCode);
        if (CollUtil.isNotEmpty(personalPrivs) && personalPrivs.contains(userId)) {
            return true;
        }

        // 2. 检查部门权限
        if (StrUtil.isBlank(deptIds)) {
            return false;
        }

        // 获取智能体的部门权限列表
        Collection<Long> deptPrivs = difyAppPrivilegeService.queryDepartmentPriv(appCode);
        if (CollUtil.isEmpty(deptPrivs)) {
            return false;
        }

        // 3. 一次性获取用户所属部门信息（包含ancestors信息）
        List<SysDeptVo> userDepts = sysDeptService.selectDeptByIds(
                Arrays.stream(deptIds.split(","))
                        .map(Long::valueOf)
                        .collect(Collectors.toList())
        );

        // 4. 检查权限（同时考虑直属部门和上级部门）
        return checkDeptPrivileges(userDepts, deptPrivs);
    }

    /**
     * 检查部门权限
     * 优化：直接使用部门的ancestors字段，避免多次查询数据库
     *
     * @param userDepts 用户所属部门列表
     * @param deptPrivs 智能体授权的部门ID集合
     * @return 是否有权限
     */
    private boolean checkDeptPrivileges(List<SysDeptVo> userDepts, Collection<Long> deptPrivs) {
        if (CollUtil.isEmpty(userDepts)) {
            return false;
        }

        // 使用Set提高查找效率
        Set<Long> privilegedDeptIds = new HashSet<>(deptPrivs);

        for (SysDeptVo dept : userDepts) {
            // 1. 检查当前部门是否有权限
            if (privilegedDeptIds.contains(dept.getDeptId())) {
                return true;
            }

            // 2. 检查上级部门是否有权限（通过ancestors字段）
            if (StrUtil.isNotEmpty(dept.getAncestors())) {
                boolean hasAncestorPrivilege = Arrays.stream(dept.getAncestors().split(","))
                        .map(Long::valueOf)
                        .anyMatch(privilegedDeptIds::contains);
                if (hasAncestorPrivilege) {
                    return true;
                }
            }
        }

        return false;
    }
}
package com.revopoint.ai.agent.bmsys.agent.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.service.BaseAuthorizationService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.idempotent.annotation.RepeatSubmit;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

/**
 * 通用授权控制器基类
 * 提供查询权限、单个授权、批量授权等通用接口
 *
 * @author Jian Zhang
 * @date 2025-01-16
 */
public abstract class BaseAuthorizationController<T> extends BaseController {

    /**
     * 获取授权服务实例
     * 子类需要实现此方法
     *
     * @return 授权服务实例
     */
    protected abstract BaseAuthorizationService<T> getAuthorizationService();

    /**
     * 获取应用详细信息（包含权限信息）
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    public R<T> getAuthorizationInfo(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return R.ok(getAuthorizationService().queryAuthorizationInfo(id));
    }

    /**
     * 查询应用的部门权限
     *
     * @param appCode 应用编码
     * @return 部门权限ID列表
     */
    @GetMapping("/departments/{appCode}")
    public R<Collection<Long>> queryDepartmentPrivileges(@NotNull(message = "应用编码不能为空") @PathVariable String appCode) {
        return R.ok(getAuthorizationService().queryDepartmentPrivileges(appCode));
    }

    /**
     * 查询应用的个人权限
     *
     * @param appCode 应用编码
     * @return 个人权限ID列表
     */
    @GetMapping("/users/{appCode}")
    public R<Collection<Long>> queryPersonalPrivileges(@NotNull(message = "应用编码不能为空") @PathVariable String appCode) {
        return R.ok(getAuthorizationService().queryPersonalPrivileges(appCode));
    }

    /**
     * 单个应用授权
     *
     * @param appCode              应用编码
     * @param departmentPrivileges 部门权限ID列表
     * @param personalPrivileges   个人权限ID列表
     * @return 是否成功
     */
    @Log(title = "授权应用", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/auth")
    @SaCheckPermission("agent:manage:grant")
    public R<Void> updateAuthorization(
            @NotNull(message = "应用编码不能为空") @RequestParam String appCode,
            @RequestParam(value = "departmentPrivileges", required = false) Collection<Long> departmentPrivileges,
            @RequestParam(value = "personalPrivileges", required = false) Collection<Long> personalPrivileges) {

        boolean result = getAuthorizationService().updateAuthorization(appCode, departmentPrivileges,
                personalPrivileges);
        return toAjax(result);
    }

    /**
     * 批量授权应用
     */
    @Log(title = "批量授权应用", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/batch")
    @SaCheckPermission("agent:manage:grant")
    public R<Void> batchAuthorization(@RequestBody BatchAuthBo batchAuthBo) {
        boolean result = getAuthorizationService().batchAuthorization(batchAuthBo);
        return toAjax(result);
    }
}
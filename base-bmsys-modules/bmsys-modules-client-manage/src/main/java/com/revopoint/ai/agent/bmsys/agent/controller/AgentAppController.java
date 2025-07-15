package com.revopoint.ai.agent.bmsys.agent.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.AgentAppBo;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppVo;
import com.revopoint.ai.agent.bmsys.agent.service.AgentAppService;
import com.revopoint.ai.agent.bmsys.agent.service.BaseAuthorizationService;
import com.revopoint.ai.agent.bmsys.agent.service.impl.AgentAppAuthorizationService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.excel.utils.ExcelUtil;
import com.revopoint.ai.agent.bmsys.common.idempotent.annotation.RepeatSubmit;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 通用智能体APP
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/agentapp")
public class AgentAppController extends BaseAuthorizationController<AgentAppVo> {

    private final AgentAppService agentAppService;
    private final AgentAppAuthorizationService agentAppAuthorizationService;

    /**
     * 获取授权服务实例
     */
    @Override
    protected BaseAuthorizationService<AgentAppVo> getAuthorizationService() {
        return agentAppAuthorizationService;
    }

    /**
     * 查询通用智能体APP列表
     */
    @SaCheckPermission("system:agentapp:list")
    @GetMapping("/list")
    public TableDataInfo<AgentAppVo> list(AgentAppBo bo, PageQuery pageQuery) {
        return agentAppService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出通用智能体APP列表
     */
    @SaCheckPermission("system:agentapp:export")
    @Log(title = "通用智能体APP", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(AgentAppBo bo, HttpServletResponse response) {
        List<AgentAppVo> list = agentAppService.queryList(bo);
        ExcelUtil.exportExcel(list, "通用智能体APP", AgentAppVo.class, response);
    }

    /**
     * 获取通用智能体APP详细信息（包含权限信息）
     *
     * @param id 主键
     */
    @SaCheckPermission("system:agentapp:query")
    @Override
    public R<AgentAppVo> getAuthorizationInfo(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return super.getAuthorizationInfo(id);
    }

    /**
     * 新增通用智能体APP
     */
    @SaCheckPermission("system:agentapp:add")
    @Log(title = "通用智能体APP", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody AgentAppBo bo) {
        return toAjax(agentAppService.insertByBo(bo));
    }

    /**
     * 修改通用智能体APP
     */
    @SaCheckPermission("system:agentapp:edit")
    @Log(title = "通用智能体APP", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody AgentAppBo bo) {
        // 只更新基本信息，权限管理已分离到独立的授权接口
        return toAjax(agentAppService.updateByBo(bo));
    }

    /**
     * 删除通用智能体APP
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:agentapp:remove")
    @Log(title = "通用智能体APP", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(agentAppService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 生成jwt密钥对
     */
    @SaCheckPermission("system:agentapp:edit")
    @RepeatSubmit()
    @GetMapping("/jwt-key-pair")
    public R<Map<String, String>> generateJwtKeyPair() {
        Map<String, String> keyPair = JwtHelper.generateKeyPair();
        return R.ok(keyPair);
    }

    /**
     * 批量授权智能体
     */
    @Log(title = "批量授权:通用智能体", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @Override
    public R<Void> batchAuthorization(@RequestBody BatchAuthBo batchAuthBo) {
        return super.batchAuthorization(batchAuthBo);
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
    @Log(title = "应用授权:通用智能体", businessType = BusinessType.UPDATE)
    public R<Void> updateAuthorization(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges) {
        return super.updateAuthorization(appCode, departmentPrivileges, personalPrivileges);
    }
}

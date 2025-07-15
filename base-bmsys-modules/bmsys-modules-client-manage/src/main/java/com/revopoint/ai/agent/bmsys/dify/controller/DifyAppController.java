package com.revopoint.ai.agent.bmsys.dify.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.revopoint.ai.agent.bmsys.agent.controller.BaseAuthorizationController;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.DifyAppBo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.agent.service.BaseAuthorizationService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.excel.utils.ExcelUtil;
import com.revopoint.ai.agent.bmsys.common.idempotent.annotation.RepeatSubmit;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.dify.domain.Workspace;
import com.revopoint.ai.agent.bmsys.dify.service.DifyAppService;
import com.revopoint.ai.agent.bmsys.dify.service.DifyService;
import com.revopoint.ai.agent.bmsys.dify.service.impl.DifyAppAuthorizationService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

/**
 * 智能体
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/agent-dify")
public class DifyAppController extends BaseAuthorizationController<DifyAppVo> {

    private final DifyAppService difyAppService;
    private final DifyService difyService;
    private final DifyAppAuthorizationService difyAppAuthorizationService;

    /**
     * 获取授权服务实例
     */
    @Override
    protected BaseAuthorizationService<DifyAppVo> getAuthorizationService() {
        return difyAppAuthorizationService;
    }

    /**
     * 查询智能体列表
     */
    @SaCheckPermission("agent:difymanage:list")
    @GetMapping("/list")
    public TableDataInfo<DifyAppVo> list(DifyAppBo bo, PageQuery pageQuery) {
        return difyAppService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出智能体列表
     */
    @SaCheckPermission("agent:difymanage:export")
    @Log(title = "Dify智能体", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DifyAppBo bo, HttpServletResponse response) {
        List<DifyAppVo> list = difyAppService.queryList(bo);
        ExcelUtil.exportExcel(list, "Dify智能体", DifyAppVo.class, response);
    }

    /**
     * 获取智能体详细信息（包含权限信息）
     *
     * @param id 主键
     */
    @SaCheckPermission("agent:difymanage:query")
    @GetMapping("/info/{id}")
    public R<DifyAppVo> getInfo(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return getAuthorizationInfo(id);
    }

    /**
     * 新增智能体
     */
    @SaCheckPermission("agent:difymanage:add")
    @Log(title = "Dify智能体", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DifyAppBo bo) {
        return toAjax(difyAppService.insertByBo(bo));
    }

    /**
     * 修改智能体
     */
    @SaCheckPermission("agent:difymanage:edit")
    @Log(title = "Dify智能体", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DifyAppBo bo) {
        // 只更新基本信息，权限管理已分离到独立的授权接口
        return toAjax(difyAppService.updateByBo(bo));
    }

    /**
     * 删除智能体
     *
     * @param ids 主键串
     */
    @SaCheckPermission("agent:difymanage:remove")
    @Log(title = "Dify智能体", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(difyAppService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 同步智能体
     */
    @SaCheckPermission("agent:difymanage:sync")
    @PostMapping("/sync")
    public R syncApp(@RequestParam("workspace") String workspace) {
        difyAppService.syncApp(workspace);
        return R.ok();
    }

    /**
     * 获取工作空间列表
     *
     * @return
     */
    @SaCheckPermission("agent:difymanage:list")
    @GetMapping("/workspaces")
    public R<List<Workspace>> getWorkspaces() {
        return R.ok(difyService.getWorkspaces());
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
    @Log(title = "授权:Dify知识库", businessType = BusinessType.UPDATE)
    public R<Void> updateAuthorization(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges) {
        return super.updateAuthorization(appCode, departmentPrivileges, personalPrivileges);
    }

    /**
     * 批量授权智能体
     */
    @Log(title = "批量授权:Dify知识库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @Override
    public R<Void> batchAuthorization(@RequestBody BatchAuthBo batchAuthBo) {
        return super.batchAuthorization(batchAuthBo);
    }
}

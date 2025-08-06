package com.revopoint.ai.agent.bmsys.mcp.controller;

import java.util.Collection;
import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.revopoint.ai.agent.bmsys.common.idempotent.annotation.RepeatSubmit;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.agent.controller.BaseAuthorizationController;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.service.BaseAuthorizationService;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.excel.utils.ExcelUtil;
import com.revopoint.ai.agent.bmsys.mcp.domain.vo.McpServerVo;
import com.revopoint.ai.agent.bmsys.mcp.domain.bo.McpServerBo;
import com.revopoint.ai.agent.bmsys.mcp.service.McpServerService;
import com.revopoint.ai.agent.bmsys.mcp.service.impl.McpServerAuthorizationService;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * MCP Server
 *
 * @author Jian Zhang
 * @date 2025-07-07
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/client/mcpserver")
public class McpServerController extends BaseAuthorizationController<McpServerVo> {

    private final McpServerService mcpServerService;
    private final McpServerAuthorizationService mcpServerAuthorizationService;

    /**
     * 获取授权服务实例
     */
    @Override
    protected BaseAuthorizationService<McpServerVo> getAuthorizationService() {
        return mcpServerAuthorizationService;
    }

    /**
     * 查询MCP Server列表
     */
    @SaCheckPermission("client:mcpserver:list")
    @GetMapping("/list")
    public TableDataInfo<McpServerVo> list(McpServerBo bo, PageQuery pageQuery) {
        return mcpServerService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询MCP Server列表
     */
    @SaCheckPermission("client:mcpserver:list")
    @GetMapping("/list/all")
    public R<Collection<McpServerVo>> listAll(McpServerBo bo) {
        return R.ok(mcpServerService.queryList(bo));
    }

    /**
     * 导出MCP Server列表
     */
    @SaCheckPermission("client:mcpserver:export")
    @Log(title = "MCP Server", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(McpServerBo bo, HttpServletResponse response) {
        List<McpServerVo> list = mcpServerService.queryList(bo);
        ExcelUtil.exportExcel(list, "MCP Server", McpServerVo.class, response);
    }

    /**
     * 获取MCP Server详细信息（包含权限信息）
     *
     * @param id 主键
     */
    @SaCheckPermission("client:mcpserver:query")
    @Override
    public R<McpServerVo> getAuthorizationInfo(@NotNull(message = "主键不能为空") @PathVariable Long id) {
        return super.getAuthorizationInfo(id);
    }

    /**
     * 新增MCP Server
     */
    @SaCheckPermission("client:mcpserver:add")
    @Log(title = "MCP Server", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody McpServerBo bo) {
        return toAjax(mcpServerService.insertByBo(bo));
    }

    /**
     * 修改MCP Server
     */
    @SaCheckPermission("client:mcpserver:edit")
    @Log(title = "MCP Server", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody McpServerBo bo) {
        return toAjax(mcpServerService.updateByBo(bo));
    }

    /**
     * 删除MCP Server
     *
     * @param ids 主键串
     */
    @SaCheckPermission("client:mcpserver:remove")
    @Log(title = "MCP Server", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(mcpServerService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 批量授权MCP Server
     */
    @Log(title = "批量授权:MCP工具", businessType = BusinessType.UPDATE)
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
    @Log(title = "授权:MCP工具", businessType = BusinessType.UPDATE)
    public R<Void> updateAuthorization(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges) {
        return super.updateAuthorization(appCode, departmentPrivileges, personalPrivileges);
    }
}

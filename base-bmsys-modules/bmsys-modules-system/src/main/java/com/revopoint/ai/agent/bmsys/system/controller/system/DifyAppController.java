package com.revopoint.ai.agent.bmsys.system.controller.system;

import java.util.List;

import com.revopoint.ai.agent.bmsys.system.dify.domain.Workspace;
import com.revopoint.ai.agent.bmsys.system.dify.service.DifyService;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.revopoint.ai.agent.bmsys.common.idempotent.annotation.RepeatSubmit;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.excel.utils.ExcelUtil;
import com.revopoint.ai.agent.bmsys.system.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.system.domain.bo.DifyAppBo;
import com.revopoint.ai.agent.bmsys.system.service.DifyAppService;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 智能体
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/agent")
public class DifyAppController extends BaseController {

    private final DifyAppService difyAppService;

    private final DifyService difyService;

    /**
     * 查询智能体列表
     */
    @SaCheckPermission("system:agent:list")
    @GetMapping("/list")
    public TableDataInfo<DifyAppVo> list(DifyAppBo bo, PageQuery pageQuery) {
        return difyAppService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出智能体列表
     */
    @SaCheckPermission("system:agent:export")
    @Log(title = "智能体", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DifyAppBo bo, HttpServletResponse response) {
        List<DifyAppVo> list = difyAppService.queryList(bo);
        ExcelUtil.exportExcel(list, "智能体", DifyAppVo.class, response);
    }

    /**
     * 获取智能体详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:agent:query")
    @GetMapping("/info/{id}")
    public R<DifyAppVo> getInfo(@NotNull(message = "主键不能为空")
                                @PathVariable Long id) {
        return R.ok(difyAppService.queryById(id));
    }

    /**
     * 新增智能体
     */
    @SaCheckPermission("system:agent:add")
    @Log(title = "智能体", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DifyAppBo bo) {
        return toAjax(difyAppService.insertByBo(bo));
    }

    /**
     * 修改智能体
     */
    @SaCheckPermission("system:agent:edit")
    @Log(title = "智能体", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DifyAppBo bo) {
        return toAjax(difyAppService.updateByBo(bo));
    }

    /**
     * 删除智能体
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:agent:remove")
    @Log(title = "智能体", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(difyAppService.deleteWithValidByIds(List.of(ids), true));
    }

    /**
     * 同步智能体
     */
    @SaCheckPermission("system:agent:sync")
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
    @SaCheckPermission("system:agent:list")
    @GetMapping("/workspaces")
    public R<List<Workspace>> getWorkspaces() {
        return R.ok(difyService.getWorkspaces());
    }
}

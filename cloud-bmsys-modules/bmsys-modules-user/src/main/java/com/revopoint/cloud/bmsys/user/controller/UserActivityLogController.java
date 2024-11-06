package com.revopoint.cloud.bmsys.user.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.revopoint.cloud.bmsys.common.idempotent.annotation.RepeatSubmit;
import com.revopoint.cloud.bmsys.common.log.annotation.Log;
import com.revopoint.cloud.bmsys.common.web.core.BaseController;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.cloud.bmsys.common.core.domain.R;
import com.revopoint.cloud.bmsys.common.core.validate.AddGroup;
import com.revopoint.cloud.bmsys.common.core.validate.EditGroup;
import com.revopoint.cloud.bmsys.common.log.enums.BusinessType;
import com.revopoint.cloud.bmsys.common.excel.utils.ExcelUtil;
import com.revopoint.cloud.bmsys.user.domain.vo.UserActivityLogVo;
import com.revopoint.cloud.bmsys.user.domain.bo.UserActivityLogBo;
import com.revopoint.cloud.bmsys.user.service.IUserActivityLogService;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 用户日志
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/user/log")
public class UserActivityLogController extends BaseController {

    private final IUserActivityLogService userActivityLogService;

    /**
     * 查询用户日志列表
     */
    @SaCheckPermission("user:log:list")
    @GetMapping("/list")
    public TableDataInfo<UserActivityLogVo> list(UserActivityLogBo bo, PageQuery pageQuery) {
        return userActivityLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户日志列表
     */
    @SaCheckPermission("user:log:export")
    @Log(title = "用户日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UserActivityLogBo bo, HttpServletResponse response) {
        List<UserActivityLogVo> list = userActivityLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户日志", UserActivityLogVo.class, response);
    }

    /**
     * 获取用户日志详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("user:log:query")
    @GetMapping("/{id}")
    public R<UserActivityLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String id) {
        return R.ok(userActivityLogService.queryById(id));
    }

    /**
     * 新增用户日志
     */
    @SaCheckPermission("user:log:add")
    @Log(title = "用户日志", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UserActivityLogBo bo) {
        return toAjax(userActivityLogService.insertByBo(bo));
    }

    /**
     * 修改用户日志
     */
    @SaCheckPermission("user:log:edit")
    @Log(title = "用户日志", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UserActivityLogBo bo) {
        return toAjax(userActivityLogService.updateByBo(bo));
    }

    /**
     * 删除用户日志
     *
     * @param ids 主键串
     */
    @SaCheckPermission("user:log:remove")
    @Log(title = "用户日志", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] ids) {
        return toAjax(userActivityLogService.deleteWithValidByIds(List.of(ids), true));
    }
}

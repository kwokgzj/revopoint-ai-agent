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
import com.revopoint.cloud.bmsys.user.domain.vo.UserInfoVo;
import com.revopoint.cloud.bmsys.user.domain.bo.UserInfoBo;
import com.revopoint.cloud.bmsys.user.service.IUserInfoService;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 用户信息
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/user/info")
public class UserInfoController extends BaseController {

    private final IUserInfoService userInfoService;

    /**
     * 查询用户信息列表
     */
    @SaCheckPermission("user:info:list")
    @GetMapping("/list")
    public TableDataInfo<UserInfoVo> list(UserInfoBo bo, PageQuery pageQuery) {
        pageQuery.setOrderByColumn("register_time desc");
        return userInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户信息列表
     */
    @SaCheckPermission("user:info:export")
    @Log(title = "用户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UserInfoBo bo, HttpServletResponse response) {
        List<UserInfoVo> list = userInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户信息", UserInfoVo.class, response);
    }

    /**
     * 获取用户信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("user:info:query")
    @GetMapping("/{id}")
    public R<UserInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String id) {
        return R.ok(userInfoService.queryById(id));
    }

    /**
     * 新增用户信息
     */
    @SaCheckPermission("user:info:add")
    @Log(title = "用户信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UserInfoBo bo) {
        return toAjax(userInfoService.insertByBo(bo));
    }

    /**
     * 修改用户信息
     */
    @SaCheckPermission("user:info:edit")
    @Log(title = "用户信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UserInfoBo bo) {
        bo.setDzone(null);
        return toAjax(userInfoService.updateByBo(bo));
    }

    /**
     * 删除用户信息（注销）
     *
     * @param ids 主键串
     */
    @SaCheckPermission("user:info:remove")
    @Log(title = "用户信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] ids) {
        return toAjax(userInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}

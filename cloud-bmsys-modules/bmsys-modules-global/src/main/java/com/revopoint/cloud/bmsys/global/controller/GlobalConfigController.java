package com.revopoint.cloud.bmsys.global.controller;

import java.util.List;

import com.revopoint.cloud.bmsys.common.core.service.CloudNotifyService;
import jakarta.annotation.Resource;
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
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalConfigVo;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalConfigBo;
import com.revopoint.cloud.bmsys.global.service.IGlobalConfigService;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 全局配置
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/global/config")
public class GlobalConfigController extends BaseController {

    private final IGlobalConfigService globalConfigService;


    @Resource
    CloudNotifyService cloudNotifyService;


    /**
     * 查询全局配置列表
     */
    @SaCheckPermission("global:config:list")
    @GetMapping("/list")
    public TableDataInfo<GlobalConfigVo> list(GlobalConfigBo bo, PageQuery pageQuery) {
        return globalConfigService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出全局配置列表
     */
    @SaCheckPermission("global:config:export")
    @Log(title = "全局配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(GlobalConfigBo bo, HttpServletResponse response) {
        List<GlobalConfigVo> list = globalConfigService.queryList(bo);
        ExcelUtil.exportExcel(list, "全局配置", GlobalConfigVo.class, response);
    }

    /**
     * 获取全局配置详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("global:config:query")
    @GetMapping("/{id}")
    public R<GlobalConfigVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(globalConfigService.queryById(id));
    }

    /**
     * 新增全局配置
     */
    @SaCheckPermission("global:config:add")
    @Log(title = "全局配置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody GlobalConfigBo bo) {
        return toAjax(globalConfigService.insertByBo(bo));
    }

    /**
     * 修改全局配置
     */
    @SaCheckPermission("global:config:edit")
    @Log(title = "全局配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody GlobalConfigBo bo) {
        return toAjax(globalConfigService.updateByBo(bo));
    }
}

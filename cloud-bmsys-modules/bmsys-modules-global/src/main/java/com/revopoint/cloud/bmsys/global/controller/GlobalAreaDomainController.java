package com.revopoint.cloud.bmsys.global.controller;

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
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaDomainVo;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalAreaDomainBo;
import com.revopoint.cloud.bmsys.global.service.IGlobalAreaDomainService;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 地区域名对应
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/global/domain")
public class GlobalAreaDomainController extends BaseController {

    private final IGlobalAreaDomainService globalAreaDomainService;

    /**
     * 查询地区域名对应列表
     */
    @SaCheckPermission("global:domain:list")
    @GetMapping("/list")
    public TableDataInfo<GlobalAreaDomainVo> list(GlobalAreaDomainBo bo, PageQuery pageQuery) {
        return globalAreaDomainService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出地区域名对应列表
     */
    @SaCheckPermission("global:domain:export")
    @Log(title = "地区域名对应", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(GlobalAreaDomainBo bo, HttpServletResponse response) {
        List<GlobalAreaDomainVo> list = globalAreaDomainService.queryList(bo);
        ExcelUtil.exportExcel(list, "地区域名对应", GlobalAreaDomainVo.class, response);
    }

    /**
     * 获取地区域名对应详细信息
     *
     * @param areaCode 主键
     */
    @SaCheckPermission("global:domain:query")
    @GetMapping("/{areaCode}")
    public R<GlobalAreaDomainVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String areaCode) {
        return R.ok(globalAreaDomainService.queryById(areaCode));
    }

    /**
     * 新增地区域名对应
     */
    @SaCheckPermission("global:domain:add")
    @Log(title = "地区域名对应", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody GlobalAreaDomainBo bo) {
        return toAjax(globalAreaDomainService.insertByBo(bo));
    }

    /**
     * 修改地区域名对应
     */
    @SaCheckPermission("global:domain:edit")
    @Log(title = "地区域名对应", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody GlobalAreaDomainBo bo) {
        return toAjax(globalAreaDomainService.updateByBo(bo));
    }

//    /**
//     * 删除地区域名对应
//     *
//     * @param areaCodes 主键串
//     */
//    @SaCheckPermission("global:domain:remove")
//    @Log(title = "地区域名对应", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{areaCodes}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable String[] areaCodes) {
//        return toAjax(globalAreaDomainService.deleteWithValidByIds(List.of(areaCodes), true));
//    }
}

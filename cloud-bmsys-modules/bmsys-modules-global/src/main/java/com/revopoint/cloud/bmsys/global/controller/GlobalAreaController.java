package com.revopoint.cloud.bmsys.global.controller;

import java.util.List;

import com.revopoint.cloud.bmsys.common.core.constant.CacheNames;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.cache.annotation.CacheEvict;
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
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaVo;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalAreaBo;
import com.revopoint.cloud.bmsys.global.service.IGlobalAreaService;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 地区名称
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/global/area")
public class GlobalAreaController extends BaseController {

    private final IGlobalAreaService globalAreaService;

    /**
     * 查询地区名称列表
     */
    @SaCheckPermission("global:area:list")
    @GetMapping("/list")
    public TableDataInfo<GlobalAreaVo> list(GlobalAreaBo bo, PageQuery pageQuery) {
        return globalAreaService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询地区中文名称列表
     */
    @SaCheckPermission("global:area:list")
    @GetMapping("/list-cn")
    public R<List<GlobalAreaVo>> listCN() {
        return R.ok(globalAreaService.queryCNList());
    }

    /**
     * 导出地区名称列表
     */
    @SaCheckPermission("global:area:export")
    @Log(title = "地区名称", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(GlobalAreaBo bo, HttpServletResponse response) {
        List<GlobalAreaVo> list = globalAreaService.queryList(bo);
        ExcelUtil.exportExcel(list, "地区名称", GlobalAreaVo.class, response);
    }

    /**
     * 获取地区名称详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("global:area:query")
    @GetMapping("/{id}")
    public R<GlobalAreaVo> getInfo(@NotNull(message = "主键不能为空")
                                   @PathVariable Long id) {
        return R.ok(globalAreaService.queryById(id));
    }

    /**
     * 新增地区名称
     */
    @SaCheckPermission("global:area:add")
    @Log(title = "地区名称", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody GlobalAreaBo bo) {
        return toAjax(globalAreaService.insertByBo(bo));
    }

    /**
     * 修改地区名称
     */
    @SaCheckPermission("global:area:edit")
    @Log(title = "地区名称", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    @CacheEvict(cacheNames = CacheNames.AREA_CN_LIST, allEntries = true)
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody GlobalAreaBo bo) {
        return toAjax(globalAreaService.updateByBo(bo));
    }

    /**
     * 删除地区名称
     *
     * @param ids 主键串
     */
    @SaCheckPermission("global:area:remove")
    @Log(title = "地区名称", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @CacheEvict(cacheNames = CacheNames.AREA_CN_LIST, allEntries = true)
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(globalAreaService.deleteWithValidByIds(List.of(ids), true));
    }
}

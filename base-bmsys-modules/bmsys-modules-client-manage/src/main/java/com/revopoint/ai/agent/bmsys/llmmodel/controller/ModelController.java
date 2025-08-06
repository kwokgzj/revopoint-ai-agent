package com.revopoint.ai.agent.bmsys.llmmodel.controller;

import java.util.Collection;
import java.util.List;

import com.revopoint.ai.agent.bmsys.llmmodel.service.LlmModelService;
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
import com.revopoint.ai.agent.bmsys.llmmodel.model.vo.ModelVo;
import com.revopoint.ai.agent.bmsys.llmmodel.model.bo.ModelBo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 模型管理
 *
 * @author yyc
 * @date 2025-06-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/client/models")
public class ModelController extends BaseController {

    private final LlmModelService modelService;

    /**
     * 查询模型管理列表
     */
    @SaCheckPermission("system:model:list")
    @GetMapping("/list")
    public TableDataInfo<ModelVo> list(ModelBo bo, PageQuery pageQuery) {
        return modelService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询模型管理列表全部
     */
    @SaCheckPermission("system:model:list")
    @GetMapping("/list/all")
    public R<Collection<ModelVo>> listAll(ModelBo bo) {
        return R.ok(modelService.queryList(bo));
    }

    /**
     * 导出模型管理列表
     */
    @SaCheckPermission("system:model:export")
    @Log(title = "模型管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ModelBo bo, HttpServletResponse response) {
        List<ModelVo> list = modelService.queryList(bo);
        ExcelUtil.exportExcel(list, "模型管理", ModelVo.class, response);
    }

    /**
     * 获取模型管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:model:query")
    @GetMapping("/{id}")
    public R<ModelVo> getInfo(@NotNull(message = "主键不能为空")
                              @PathVariable Long id) {
        return R.ok(modelService.queryById(id));
    }

    /**
     * 新增模型管理
     */
    @SaCheckPermission("system:model:add")
    @Log(title = "模型管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ModelBo bo) {
        return toAjax(modelService.insertByBo(bo));
    }

    /**
     * 修改模型管理
     */
    @SaCheckPermission("system:model:edit")
    @Log(title = "模型管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ModelBo bo) {
        return toAjax(modelService.updateByBo(bo));
    }

    /**
     * 删除模型管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:model:remove")
    @Log(title = "模型管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(modelService.deleteWithValidByIds(List.of(ids), true));
    }
}

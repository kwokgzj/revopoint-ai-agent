package com.revopoint.ai.agent.bmsys.prompt.controller;

import java.util.List;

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
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTemplateBo;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTemplateService;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 提示词模版
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/client/prompt")
public class PromptTemplateController extends BaseController {

    private final PromptTemplateService promptTemplateService;

    /**
     * 查询提示词模版列表
     */
    @SaCheckPermission("client:prompt:list")
    @GetMapping("/list")
    public TableDataInfo<PromptTemplateVo> list(PromptTemplateBo bo, PageQuery pageQuery) {
        return promptTemplateService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出提示词模版列表
     */
    @SaCheckPermission("client:prompt:export")
    @Log(title = "提示词模版", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PromptTemplateBo bo, HttpServletResponse response) {
        List<PromptTemplateVo> list = promptTemplateService.queryList(bo);
        ExcelUtil.exportExcel(list, "提示词模版", PromptTemplateVo.class, response);
    }

    /**
     * 获取提示词模版详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("client:prompt:query")
    @GetMapping("/{id}")
    public R<PromptTemplateVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(promptTemplateService.queryById(id));
    }

    /**
     * 新增提示词模版
     */
    @SaCheckPermission("client:prompt:add")
    @Log(title = "提示词模版", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PromptTemplateBo bo) {
        return toAjax(promptTemplateService.insertByBo(bo));
    }

    /**
     * 修改提示词模版
     */
    @SaCheckPermission("client:prompt:edit")
    @Log(title = "提示词模版", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PromptTemplateBo bo) {
        return toAjax(promptTemplateService.updateByBo(bo));
    }

    /**
     * 删除提示词模版
     *
     * @param ids 主键串
     */
    @SaCheckPermission("client:prompt:remove")
    @Log(title = "提示词模版", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(promptTemplateService.deleteWithValidByIds(List.of(ids), true));
    }
}

package com.revopoint.ai.agent.bmsys.prompt.controller;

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
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.excel.utils.ExcelUtil;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTagBo;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTagService;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;

/**
 * 提示词标签管理
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/client/prompttag")
public class PromptTagController extends BaseController {

    private final PromptTagService promptTagService;

    /**
     * 查询提示词标签管理列表
     */
    @SaCheckPermission("client:prompttag:list")
    @GetMapping("/list")
    public TableDataInfo<PromptTagVo> list(PromptTagBo bo, PageQuery pageQuery) {
        return promptTagService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询所有提示词标签列表
     */
    @SaCheckPermission("client:prompttag:list")
    @GetMapping("/list/all")
    public R<Collection<PromptTagVo>> listAll(PromptTagBo bo) {
        Collection<PromptTagVo> promptTagVos = promptTagService.queryList(bo);
        return R.ok(promptTagVos);
    }


    /**
     * 导出提示词标签管理列表
     */
    @SaCheckPermission("client:prompttag:export")
    @Log(title = "提示词标签管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PromptTagBo bo, HttpServletResponse response) {
        List<PromptTagVo> list = promptTagService.queryList(bo);
        ExcelUtil.exportExcel(list, "提示词标签管理", PromptTagVo.class, response);
    }

    /**
     * 获取提示词标签管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("client:prompttag:query")
    @GetMapping("/{id}")
    public R<PromptTagVo> getInfo(@NotNull(message = "主键不能为空")
                                  @PathVariable Long id) {
        return R.ok(promptTagService.queryById(id));
    }

    /**
     * 新增提示词标签管理
     */
    @SaCheckPermission("client:prompttag:add")
    @Log(title = "提示词标签管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PromptTagBo bo) {
        return toAjax(promptTagService.insertByBo(bo));
    }

    /**
     * 修改提示词标签管理
     */
    @SaCheckPermission("client:prompttag:edit")
    @Log(title = "提示词标签管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PromptTagBo bo) {
        return toAjax(promptTagService.updateByBo(bo));
    }

    /**
     * 删除提示词标签管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("client:prompttag:remove")
    @Log(title = "提示词标签管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(promptTagService.deleteWithValidByIds(List.of(ids), true));
    }
}

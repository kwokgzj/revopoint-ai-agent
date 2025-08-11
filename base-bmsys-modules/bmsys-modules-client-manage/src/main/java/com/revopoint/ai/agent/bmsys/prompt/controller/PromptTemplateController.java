package com.revopoint.ai.agent.bmsys.prompt.controller;

import java.util.Collection;
import java.util.List;

import com.revopoint.ai.agent.bmsys.agent.controller.BaseAuthorizationController;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.service.BaseAuthorizationService;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptAuthorizationService;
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
public class PromptTemplateController extends BaseAuthorizationController<PromptTemplateVo> {

    private final PromptTemplateService promptTemplateService;
    private final PromptAuthorizationService promptAuthorizationService;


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
    @Override
    @SaCheckPermission("client:prompt:query")
    public R<PromptTemplateVo> getAuthorizationInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return super.getAuthorizationInfo(id);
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

    /**
     * 获取授权服务实例
     * 子类需要实现此方法
     *
     * @return 授权服务实例
     */
    @Override
    protected BaseAuthorizationService<PromptTemplateVo> getAuthorizationService() {
        return promptAuthorizationService;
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
    @Log(title = "批量授权:提示词", businessType = BusinessType.UPDATE)
    @SaCheckPermission("client:prompt:grant")
    @RepeatSubmit()
    public R<Void> updateAuthorization(String appCode, Collection<Long> departmentPrivileges, Collection<Long> personalPrivileges) {
        return super.updateAuthorization(appCode, departmentPrivileges, personalPrivileges);
    }

    /**
     * 批量授权应用
     *
     * @param batchAuthBo
     */
    @Override
    @Log(title = "授权:提示词", businessType = BusinessType.UPDATE)
    @SaCheckPermission("client:prompt:grant")
    public R<Void> batchAuthorization(BatchAuthBo batchAuthBo) {
        return super.batchAuthorization(batchAuthBo);
    }
}

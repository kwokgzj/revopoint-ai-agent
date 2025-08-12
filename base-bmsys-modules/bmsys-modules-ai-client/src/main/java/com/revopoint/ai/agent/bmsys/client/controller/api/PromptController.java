/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file PromptController.java
 *   @brief 提示词控制器
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-08-06   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.revopoint.ai.agent.bmsys.client.domain.prompt.PromptListResp;
import com.revopoint.ai.agent.bmsys.client.service.PromptService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 提示词控制器
 *
 * @author zhangjian
 * @date 2025/08/06 14:00
 **/
@Slf4j
@RestController
@RequestMapping("/api/prompt")
public class PromptController {


    @Resource
    PromptService promptService;

    /**
     * 获取提示词列表
     *
     * @return
     */
    @SaCheckLogin
    @GetMapping
    public R<PromptListResp> getPromptList() {
        Long userId = LoginHelper.getUserId();
        boolean superAdmin = LoginHelper.isSuperAdmin();
        log.info("userId: {}, superAdmin: {}", userId, superAdmin);
        PromptListResp resp = promptService.getPromptList(userId, superAdmin);
        return R.ok(resp);
    }

    /**
     * 获取提示词详情
     *
     * @param promptId
     * @return
     */
    @SaCheckLogin
    @GetMapping("/{promptId}")
    public R<PromptTemplateVo> getPromptDetail(@PathVariable Long promptId) {
        Long userId = LoginHelper.getUserId();
        boolean superAdmin = LoginHelper.isSuperAdmin();
//        log.info("userId: {}, superAdmin: {}", userId, superAdmin);
        PromptTemplateVo vo = promptService.getPromptDetail(promptId, userId, superAdmin);
        if (!"N".equals(vo.getStatus())) {
            throw new ServiceException("Prompt not found!");
        }
        return R.ok(vo);
    }

}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyAgentController.java
 *   @brief Dify智能体对话控制器
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-01
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-01   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.controller.system;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.system.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.system.service.DifyAgentService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Dify智能体对话控制器
 *
 * @author zhangjian
 * @date 2025/04/01 15:47
 **/
@Slf4j
@RestController
@RequestMapping("/system/dify-agent")
public class DifyAgentController {

    @Resource
    DifyAgentService difyAgentService;

    /**
     * 查询用户可用的智能体列表
     *
     * @return
     */
    @SaCheckPermission("agent:agent:list")
    @GetMapping("/list")
    public R<List<DifyAppVo>> getUserAvailableAgents() {
        Long userId = LoginHelper.getUserId();
        boolean superAdmin = LoginHelper.isSuperAdmin();
        log.info("userId: {}, superAdmin: {}", userId, superAdmin);
        List<DifyAppVo> difyAppVos = difyAgentService.getUserAvailableAgents(userId, superAdmin);
        return R.ok(difyAppVos);
    }

    /**
     * 获取智能体对话的URL和秘钥
     */
    @SaCheckPermission("agent:agent:chat")
    @GetMapping("/chat/{appcode}")
    public R<String> getChatUrlAndSecret(@PathVariable String appcode) {
        Long userId = LoginHelper.getUserId();
        String chatUrl = difyAgentService.getDifyAppChatUrl(userId, appcode);
        return R.ok("success", chatUrl);
    }

}

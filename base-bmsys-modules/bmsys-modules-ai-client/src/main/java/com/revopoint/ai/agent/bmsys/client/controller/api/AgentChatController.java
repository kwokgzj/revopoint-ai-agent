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


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppBriefVo;
import com.revopoint.ai.agent.bmsys.client.service.AgentChatService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 通用智能体对话控制器
 *
 * @author zhangjian
 * @date 2025/05/08 15:47
 **/
@Slf4j
@RestController
@RequestMapping("/system/agent-app")
public class AgentChatController {

    @Resource
    AgentChatService agentChatService;

    /**
     * 查询用户可用的智能体列表
     *
     * @return
     */
    @SaCheckLogin
    @GetMapping("/list")
    public R<List<AgentAppBriefVo>> getUserAvailableAgents() {
        Long userId = LoginHelper.getUserId();
        boolean superAdmin = LoginHelper.isSuperAdmin();
        log.info("userId: {}, superAdmin: {}", userId, superAdmin);
        List<AgentAppBriefVo> agentAppVos = agentChatService.getUserAvailableAgents(userId, superAdmin);
        return R.ok(agentAppVos);
    }

    /**
     * 获取智能体对话的URL和秘钥
     */
    @SaCheckLogin
    @GetMapping("/chat/{appcode}")
    public R<String> getChatUrlAndSecret(@PathVariable String appcode) {
        Long userId = LoginHelper.getUserId();
        String chatUrl = agentChatService.getAppChatUrl(userId, appcode);
        return R.ok("success", chatUrl);
    }

}

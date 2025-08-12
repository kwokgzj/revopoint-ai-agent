/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyAgentServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-04-01
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-01   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.URLUtil;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.agent.utils.AppPrivilegeUtils;
import com.revopoint.ai.agent.bmsys.agent.utils.DifySecretUtil;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.dify.config.DifyConfig;
import com.revopoint.ai.agent.bmsys.client.service.DifyAgentService;
import com.revopoint.ai.agent.bmsys.dify.service.DifyAppService;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.service.ISysUserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author zhangjian
 * @date 2025/04/01 15:51
 **/
@Slf4j
@Service
@AllArgsConstructor
public class DifyAgentServiceImpl implements DifyAgentService {

    private final AppPrivilegeService appPrivilegeService;
    private final AppPrivilegeUtils appPrivilegeUtils;
    private final DifyAppService difyAppService;
    private final ISysUserService sysUserService;
    private final DifyConfig difyConfig;


    /**
     * 获取用户可用的智能体
     *
     * @param userId     当前用户的ID
     * @param superAdmin 是否为超管
     * @return
     */
    @Override
    public List<DifyAppVo> getUserAvailableAgents(Long userId, boolean superAdmin) {
        List<DifyAppVo> enableApps = difyAppService.getEnableApps();

        if (CollUtil.isEmpty(enableApps)) {
            return Collections.emptyList();
        }
        // 1. 超管可以使用所有
        if (superAdmin) {
            return enableApps;
        }

        // 查找普通用户可用的智能体

        // 2. 获取用户信息（主要是部门信息）
        SysUserVo user = sysUserService.selectUserById(userId);
        if (user == null) {
            return Collections.emptyList();
        }

        // 3. 收集所有可用的智能体
        List<DifyAppVo> hasPrivApps = enableApps.stream()
                .filter(app -> checkUserAgentAccess(userId, user.getDeptId(), app.getAppCode()))
                .collect(Collectors.toList());

        return hasPrivApps;
    }

    /**
     * 获取智能体对话地址
     *
     * @param userId
     * @param appcode 智能体编码
     * @return
     */
    @Override
    public String getDifyAppChatUrl(Long userId, String appcode) {
        // 获取用户信息（主要是部门信息）
        SysUserVo user = sysUserService.selectUserById(userId);
        if (user == null) {
            throw new ServiceException("用户信息不存在");
        }
        // 校验智能体是否存在
        DifyAppVo difyApp = difyAppService.getByAppCode(appcode);
        if (difyApp == null) {
            throw new ServiceException("智能体不存在");
        }

        // 校验用户是否有权限访问智能体
        boolean access = checkUserAgentAccess(userId, user.getDeptId(), appcode);
        if (!access) {
            throw new ServiceException("无权限访问智能体");
        }

        // 获取智能体对话地址
        String baseWebUrl = difyConfig.getBaseWebUrl();
        // 获取类型
        String pageType = getPageTypeByMode(difyApp.getMode());
        // 生成秘钥
        String secretKey = DifySecretUtil.generateChatSecretKey(userId, difyApp.getAppId(), user.getNickName(), difyConfig.getChatAesKey());
        // 拼接url
        String url = URLUtil.completeUrl(baseWebUrl, pageType + "/" + difyApp.getAppCode() + "?X-DD-AuthKey=" + secretKey);
        log.info("用户[{}]访问Dify智能体[{}]的地址: {}", userId, appcode, url);
        return url;
    }


    private String getPageTypeByMode(String mode) {
        //workflow
        //advanced-chat
        //completion
        //agent-chat
        //chat
        switch (mode) {
            case "workflow":
                return "workflow";
            case "completion":
                return "completion";
            default:
                return "chat";

        }

    }

    /**
     * 检查用户是否有权限访问特定智能体
     * 复用DifyAppPrivilegeUtils中的逻辑，避免重复代码
     *
     * @param userId  用户ID
     * @param deptIds 用户部门ID列表
     * @param appCode 智能体编码
     * @return 是否有权限
     */
    private boolean checkUserAgentAccess(Long userId, String deptIds, String appCode) {
        return appPrivilegeUtils.checkUserPrivilege(userId, deptIds, appCode);
    }
}

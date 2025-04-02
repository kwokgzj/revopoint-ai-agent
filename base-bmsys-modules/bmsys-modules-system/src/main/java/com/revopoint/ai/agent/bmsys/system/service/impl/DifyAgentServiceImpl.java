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


package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.file.PathUtil;
import cn.hutool.core.util.URLUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.AES;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.system.dify.config.DifyConfig;
import com.revopoint.ai.agent.bmsys.system.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.service.DifyAgentService;
import com.revopoint.ai.agent.bmsys.system.service.DifyAppPrivilegeService;
import com.revopoint.ai.agent.bmsys.system.service.DifyAppService;
import com.revopoint.ai.agent.bmsys.system.service.ISysUserService;
import com.revopoint.ai.agent.bmsys.system.util.DifyAppPrivilegeUtils;
import com.revopoint.ai.agent.bmsys.system.util.DifySecretUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.file.PathUtils;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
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

    private final DifyAppPrivilegeService difyAppPrivilegeService;
    private final DifyAppPrivilegeUtils difyAppPrivilegeUtils;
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
        return enableApps.stream()
                .filter(app -> checkUserAgentAccess(userId, user.getDeptId(), app.getAppCode()))
                .collect(Collectors.toList());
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
        log.info("用户[{}]访问智能体[{}]的地址: {}", userId, appcode, url);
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
        return difyAppPrivilegeUtils.checkUserPrivilege(userId, deptIds, appCode);
    }
}

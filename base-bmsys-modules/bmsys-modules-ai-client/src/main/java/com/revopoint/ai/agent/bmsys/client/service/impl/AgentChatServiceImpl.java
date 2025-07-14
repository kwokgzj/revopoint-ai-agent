/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file AgentChatServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-05-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-05-07   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.URLUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppBriefVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.AgentAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.AgentAppService;
import com.revopoint.ai.agent.bmsys.client.service.AgentChatService;
import com.revopoint.ai.agent.bmsys.agent.utils.AppPrivilegeUtils;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.service.ISysUserService;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtProperties;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author zhangjian
 * @date 2025/05/07 14:23
 **/
@Slf4j
@Service
@AllArgsConstructor
public class AgentChatServiceImpl implements AgentChatService {

    private final AgentAppService agentAppService;
    private final AppPrivilegeUtils appPrivilegeUtils;
    private final ISysUserService sysUserService;
    private final AgentAppMapper agentAppMapper;

    /**
     * 查询用户可用的智能体列表
     *
     * @param userId
     * @param superAdmin
     * @return
     */
    @Override
    public List<AgentAppBriefVo> getUserAvailableAgents(Long userId, boolean superAdmin) {
        List<AgentAppBriefVo> enableApps = agentAppService.getEnableApps();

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
                .filter(app -> checkUserAgentAccess(userId, user.getDeptId(), app.getAppId()))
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
    public String getAppChatUrl(Long userId, String appcode) {
        // 获取用户信息（主要是部门信息）
        SysUserVo user = sysUserService.selectUserById(userId);
        if (user == null) {
            throw new ServiceException("用户信息不存在");
        }
        // 校验智能体是否存在
        AgentApp agentApp = agentAppMapper.selectOne(
                new LambdaQueryWrapper<AgentApp>()
                        .eq(AgentApp::getAppId, appcode)
        );
        if (agentApp == null) {
            throw new ServiceException("智能体不存在");
        }

        // 校验用户是否有权限访问智能体
        boolean access = checkUserAgentAccess(userId, user.getDeptId(), appcode);
        if (!access) {
            throw new ServiceException("无权限访问智能体");
        }

        // 生成秘钥
        JwtProperties jwtProperties = new JwtProperties();
        jwtProperties.setPublicKey(agentApp.getAppJwtPubKey());
        jwtProperties.setPrivateKey(agentApp.getAppJwtPrivKey());
        jwtProperties.setDefaultAudience(agentApp.getAppId());

        JwtHelper jwtHelper = new JwtHelper(jwtProperties);
        JwtPayload jwtPayload = new JwtPayload();
        jwtPayload.setUserId(userId + "");
        jwtPayload.setJobNumber(user.getUserName());
        jwtPayload.setUserName(user.getNickName());

        String secretKey = jwtHelper.createToken(jwtPayload);
        // 拼接url
        String appBaseUrl = agentApp.getUrl();
        String joinParam = appBaseUrl.contains("?") ? "&" : "?";

        String url = URLUtil.normalize(appBaseUrl + joinParam + agentApp.getTokenParamKey() + "=" + secretKey);
        log.info("用户[{}]访问智能体[{}]的地址: {}", userId, appcode, url);
        return url;
    }

    /**
     * 检查用户是否有权限访问特定智能体
     * 复用AppPrivilegeUtils中的逻辑，避免重复代码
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

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file PromptAuthorizationService.java
 *   @brief 提示词权限管理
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


package com.revopoint.ai.agent.bmsys.prompt.service;

import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.agent.service.impl.AbstractAuthorizationService;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 提示词权限管理
 *
 * @author zhangjian
 * @date 2025/08/06 16:40
 **/
@Slf4j
@Service
@RequiredArgsConstructor
public class PromptAuthorizationService extends AbstractAuthorizationService<PromptTemplateVo> {


    @Resource
    PromptTemplateService promptTemplateService;

    /**
     * 根据应用ID列表获取应用编码列表
     * 子类需要实现此方法
     *
     * @param appIds 应用ID列表
     * @return 应用编码列表
     */
    @Override
    protected List<String> getAppCodesByIds(List<Long> appIds) {
        // 直接将ID转换为String作为应用编码
        return appIds.stream()
                .map(String::valueOf)
                .collect(Collectors.toList());
    }

    /**
     * 查询应用的授权信息
     *
     * @param appId 应用ID
     * @return 应用信息包含权限
     */
    @Override
    public PromptTemplateVo queryAuthorizationInfo(Long appId) {
        PromptTemplateVo promptTemplateVo = promptTemplateService.queryById(appId);
        if (promptTemplateVo != null) {
            // 使用id作为应用编码查询权限信息
            String appCode = String.valueOf(promptTemplateVo.getId());
            promptTemplateVo.setDepartmentPrivileges(appPrivilegeService.queryDepartmentPriv(appCode));
            promptTemplateVo.setPersonalPrivileges(appPrivilegeService.queryUserPriv(appCode));
        }
        return promptTemplateVo;
    }

    /**
     * 获取应用类型标识
     *
     * @return 应用类型
     */
    @Override
    public String getAppType() {
        return AppPrivilegeService.APP_TYPE_PROMPT;
    }
}

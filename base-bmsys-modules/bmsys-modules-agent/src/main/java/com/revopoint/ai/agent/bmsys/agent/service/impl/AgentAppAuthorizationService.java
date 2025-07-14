package com.revopoint.ai.agent.bmsys.agent.service.impl;

import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.AgentAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * AgentApp授权服务实现
 * 
 * @author Jian Zhang
 * @date 2025-01-16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AgentAppAuthorizationService extends AbstractAuthorizationService<AgentAppVo> {

    private final AgentAppMapper agentAppMapper;

    /**
     * 查询应用的授权信息
     * 
     * @param appId 应用ID
     * @return 应用信息包含权限
     */
    @Override
    public AgentAppVo queryAuthorizationInfo(Long appId) {
        AgentAppVo agentAppVo = agentAppMapper.selectVoById(appId);
        if (agentAppVo != null) {
            // 查询权限信息
            agentAppVo.setDepartmentPrivileges(appPrivilegeService.queryDepartmentPriv(agentAppVo.getAppId()));
            agentAppVo.setPersonalPrivileges(appPrivilegeService.queryUserPriv(agentAppVo.getAppId()));
        }
        return agentAppVo;
    }

    /**
     * 获取应用类型标识
     * 
     * @return 应用类型
     */
    @Override
    public String getAppType() {
        return AppPrivilegeService.APP_TYPE_AGENT;
    }

    /**
     * 根据应用ID列表获取应用编码列表
     * 
     * @param appIds 应用ID列表
     * @return 应用编码列表
     */
    @Override
    protected List<String> getAppCodesByIds(List<Long> appIds) {
        List<AgentApp> apps = agentAppMapper.selectBatchIds(appIds);
        return apps.stream()
                .map(AgentApp::getAppId)
                .collect(Collectors.toList());
    }
}
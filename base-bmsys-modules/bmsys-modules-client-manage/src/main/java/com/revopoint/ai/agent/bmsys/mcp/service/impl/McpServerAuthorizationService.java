package com.revopoint.ai.agent.bmsys.mcp.service.impl;

import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.agent.service.impl.AbstractAuthorizationService;
import com.revopoint.ai.agent.bmsys.mcp.domain.McpServer;
import com.revopoint.ai.agent.bmsys.mcp.domain.vo.McpServerVo;
import com.revopoint.ai.agent.bmsys.mcp.mapper.McpServerMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * MCP Server授权服务实现
 * 
 * @author Jian Zhang
 * @date 2025-01-16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class McpServerAuthorizationService extends AbstractAuthorizationService<McpServerVo> {

    private final McpServerMapper mcpServerMapper;

    /**
     * 查询应用的授权信息
     * 
     * @param appId 应用ID
     * @return 应用信息包含权限
     */
    @Override
    public McpServerVo queryAuthorizationInfo(Long appId) {
        McpServerVo mcpServerVo = mcpServerMapper.selectVoById(appId);
        if (mcpServerVo != null) {
            // 使用id作为应用编码查询权限信息
            String appCode = String.valueOf(mcpServerVo.getId());
            mcpServerVo.setDepartmentPrivileges(appPrivilegeService.queryDepartmentPriv(appCode));
            mcpServerVo.setPersonalPrivileges(appPrivilegeService.queryUserPriv(appCode));
        }
        return mcpServerVo;
    }

    /**
     * 获取应用类型标识
     * 
     * @return 应用类型
     */
    @Override
    public String getAppType() {
        return AppPrivilegeService.APP_TYPE_MCP;
    }

    /**
     * 根据应用ID列表获取应用编码列表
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
}
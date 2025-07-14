package com.revopoint.ai.agent.bmsys.dify.service.impl;

import com.revopoint.ai.agent.bmsys.agent.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.DifyAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.agent.service.impl.AbstractAuthorizationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DifyApp授权服务实现
 * 
 * @author Jian Zhang
 * @date 2025-01-16
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DifyAppAuthorizationService extends AbstractAuthorizationService<DifyAppVo> {

    private final DifyAppMapper difyAppMapper;

    /**
     * 查询应用的授权信息
     * 
     * @param appId 应用ID
     * @return 应用信息包含权限
     */
    @Override
    public DifyAppVo queryAuthorizationInfo(Long appId) {
        DifyAppVo difyAppVo = difyAppMapper.selectVoById(appId);
        if (difyAppVo != null) {
            // 查询权限信息
            difyAppVo.setDepartmentPrivileges(appPrivilegeService.queryDepartmentPriv(difyAppVo.getAppCode()));
            difyAppVo.setPersonalPrivileges(appPrivilegeService.queryUserPriv(difyAppVo.getAppCode()));
        }
        return difyAppVo;
    }

    /**
     * 获取应用类型标识
     * 
     * @return 应用类型
     */
    @Override
    public String getAppType() {
        return AppPrivilegeService.APP_TYPE_DIFY;
    }

    /**
     * 根据应用ID列表获取应用编码列表
     * 
     * @param appIds 应用ID列表
     * @return 应用编码列表
     */
    @Override
    protected List<String> getAppCodesByIds(List<Long> appIds) {
        List<DifyApp> apps = difyAppMapper.selectBatchIds(appIds);
        return apps.stream()
                .map(DifyApp::getAppCode)
                .collect(Collectors.toList());
    }
}
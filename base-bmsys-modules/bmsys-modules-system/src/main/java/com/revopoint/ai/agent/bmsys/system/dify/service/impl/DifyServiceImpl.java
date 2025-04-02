/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-03-31
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-31   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dify.service.impl;

import cn.hutool.Hutool;
import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.http.Method;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.system.dify.config.DifyConfig;
import com.revopoint.ai.agent.bmsys.system.dify.domain.App;
import com.revopoint.ai.agent.bmsys.system.dify.domain.AppInfo;
import com.revopoint.ai.agent.bmsys.system.dify.domain.Workspace;
import com.revopoint.ai.agent.bmsys.system.dify.service.DifyService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author zhangjian
 * @date 2025/03/31 14:42
 **/
@Slf4j
@Service
@AllArgsConstructor
public class DifyServiceImpl implements DifyService {

    private final DifyConfig difyConfig;

    /**
     * 获取APP列表
     *
     * @param workspaceId Dify中的工作空间ID
     * @return
     */
    @Override
    public List<App> getApps(String workspaceId) {
        // Api: /console/api/apps?page=1&limit=999999&name=
        // Header: Authorization: Bearer {token}, X-WORKSPACE-ID: {workspaceId}
        JSONObject resp = executeDifyRequest(Method.GET, "/console/api/apps?page=1&limit=999999", workspaceId);
        List<App> apps = resp.getBeanList("data", App.class);
        log.debug("获取Dify APP列表成功: {}", apps);
        return apps;
    }

    /**
     * 获取APP信息
     *
     * @param appId       APPID
     * @param workspaceId Dify中的工作空间ID
     * @return
     */
    @Override
    public AppInfo getAppInfo(String appId, String workspaceId) {
        // Api:GET /console/api/apps/{appId}
        // Header: Authorization: Bearer {token}, X-WORKSPACE-ID: {workspaceId}
        JSONObject resp = executeDifyRequest(Method.GET, "/console/api/apps/" + appId, workspaceId);
        AppInfo appInfo = resp.toBean(AppInfo.class);
        log.debug("获取Dify APP信息成功: {}", appInfo);
        return appInfo;
    }

    /**
     * 获取工作空间列表
     *
     * @return
     */
    @Override
    public List<Workspace> getWorkspaces() {
        // Api: /console/api/workspaces
        JSONObject workspaceResp = executeDifyRequest(Method.GET, "/console/api/workspaces", difyConfig.getDefaultWorkSpaceId());
        List<Workspace> workspaces = workspaceResp.getBeanList("workspaces", Workspace.class);
        log.debug("获取Dify工作空间列表成功: {}", workspaces);
        return workspaces;
    }

    /**
     * 执行Dify API请求的通用方法
     *
     * @param method HTTP请求方法
     * @param path   API路径
     * @return API响应数据
     */
    private JSONObject executeDifyRequest(Method method, String path, String workspaceId) {
        String url = difyConfig.getBaseApiUrl() + path;
        log.debug("开始请求Dify API - 方法: {}, URL: {}", method, url);

        try {
            HttpResponse response = HttpUtil.createRequest(method, url)
                    .header("Authorization", "Bearer " + difyConfig.getAdminApiKey())
                    .header("X-WORKSPACE-ID", workspaceId)
                    .execute();

            if (!response.isOk()) {
                log.error("Dify API请求失败 - 状态码: {}, 响应内容: {}", response.getStatus(), response.body());
                throw new ServiceException("Dify API请求失败");
            }

            String body = response.body();
            log.debug("Dify API请求成功 - 原始响应数据: {}", body);
            JSONObject jsonResponse = JSONUtil.toBean(body, JSONObject.class);
            if (jsonResponse == null) {
                log.error("Dify API响应解析失败 - 响应内容: {}", body);
                throw new ServiceException("Dify API响应解析失败");
            }
            return jsonResponse;
        } catch (Exception e) {
            log.error("Dify API请求异常 - URL: {}, 错误: {}", url, ExceptionUtil.stacktraceToString(e));
            throw new ServiceException("Dify API请求异常");
        }
    }
}

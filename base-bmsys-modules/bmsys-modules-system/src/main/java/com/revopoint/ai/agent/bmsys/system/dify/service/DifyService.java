/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyService.java
 *   @brief Dify对接的相关的服务
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-31
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-31   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dify.service;

import com.revopoint.ai.agent.bmsys.system.dify.domain.App;
import com.revopoint.ai.agent.bmsys.system.dify.domain.AppInfo;
import com.revopoint.ai.agent.bmsys.system.dify.domain.Workspace;

import java.util.List;

/**
 * Dify对接的相关的服务
 *
 * @author zhangjian
 * @date 2025/03/31 14:35
 **/
public interface DifyService {

    /**
     * 获取APP列表
     *
     * @param workspaceId Dify中的工作空间ID
     * @return
     */
    List<App> getApps(String workspaceId);


    /**
     * 获取APP信息
     *
     * @param appId
     * @return
     */
    AppInfo getAppInfo(String appId, String workspaceId);


    /**
     * 获取工作空间列表
     *
     * @return
     */
    List<Workspace> getWorkspaces();

}

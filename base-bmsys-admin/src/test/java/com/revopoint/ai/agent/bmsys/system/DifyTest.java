/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyTest.java
 *   @brief 测试Dify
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


package com.revopoint.ai.agent.bmsys.system;

import com.revopoint.ai.agent.bmsys.system.dify.config.DifyConfig;
import com.revopoint.ai.agent.bmsys.system.dify.domain.App;
import com.revopoint.ai.agent.bmsys.system.dify.domain.AppInfo;
import com.revopoint.ai.agent.bmsys.system.dify.domain.Workspace;
import com.revopoint.ai.agent.bmsys.system.dify.service.DifyService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * 测试Dify
 *
 * @author zhangjian
 * @date 2025/03/31 16:39
 **/
@SpringBootTest
public class DifyTest {

    @Resource
    DifyService difyService;

    @Resource
    DifyConfig difyConfig;

    @Test
    public void testGetWorkspace() {
        List<Workspace> workspaces = difyService.getWorkspaces();
        System.out.println(workspaces);
    }

    @Test
    public void testGetApps() {
        List<App> apps = difyService.getApps(difyConfig.getDefaultWorkSpaceId());
        System.out.println(apps);
    }

    @Test
    public void testGetAppInfo() {
        AppInfo appInfo = difyService.getAppInfo("1ccd20da-d39b-43dd-8a23-958271b939ee", difyConfig.getDefaultWorkSpaceId());
        System.out.println(appInfo);
    }

}

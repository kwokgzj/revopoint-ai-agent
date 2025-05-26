/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifySyncJob.java
 *   @brief dify平台的同步任务
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-07   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.dify.task;

import cn.hutool.core.exceptions.ExceptionUtil;
import com.revopoint.ai.agent.bmsys.dify.domain.Workspace;
import com.revopoint.ai.agent.bmsys.dify.service.DifyAppService;
import com.revopoint.ai.agent.bmsys.dify.service.DifyService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * dify平台的同步任务
 *
 * @author zhangjian
 * @date 2025/04/07 10:54
 **/
@Slf4j
@Component
public class DifySyncJob {

    @Resource
    DifyAppService difyAppService;

    @Resource
    DifyService difyService;


    /**
     * 同步Dify平台的应用
     */
    @XxlJob("syncDifyApp")
    public void syncDifyApp() {
        XxlJobHelper.log("同步Dify平台的应用开始");
        try {
            // 先获取所有的工作空间
            List<Workspace> workspaces = difyService.getWorkspaces();
            XxlJobHelper.log("获取到的工作空间数量: {}", workspaces.size());
            for (Workspace workspace : workspaces) {
                XxlJobHelper.log("开始同步工作空间: {}({})", workspace.getName(), workspace.getId());
                difyAppService.syncApp(workspace.getId());
                XxlJobHelper.log("同步工作空间内应用: {}({})完成", workspace.getName(), workspace.getId());
            }
            XxlJobHelper.handleSuccess();
        } catch (Exception e) {
            log.error("同步Dify平台的应用失败: {}", ExceptionUtil.stacktraceToString(e));
            XxlJobHelper.log("同步Dify平台的应用失败: {}", ExceptionUtil.stacktraceToString(e));
            XxlJobHelper.handleFail("同步Dify平台的应用失败");
        }
        XxlJobHelper.log("同步Dify平台的应用结束");


    }

}

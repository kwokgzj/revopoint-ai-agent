/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkSyncTask.java
 *   @brief 钉钉同步任务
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


package com.revopoint.ai.agent.bmsys.system.dingtalk.task;

import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.util.NumberUtil;
import com.revopoint.ai.agent.bmsys.system.service.ISysConfigService;
import com.revopoint.ai.agent.bmsys.system.service.ISysDeptService;
import com.revopoint.ai.agent.bmsys.system.service.ISysUserService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 钉钉同步任务
 *
 * @author zhangjian
 * @date 2025/04/07 10:02
 **/
@Slf4j
@Component
public class DingtalkSyncJob {

    @Resource
    ISysDeptService sysDeptService;

    @Resource
    ISysUserService userService;


    @Resource
    ISysConfigService sysConfigService;


    /**
     * 全量从钉钉同步部门和用户信息
     */
    @XxlJob("syncDingtalkDeptAndUserJob")
    public void syncDingtalkDeptAndUserJob() {
        log.info("全量从钉钉同步部门和用户信息开始");
        XxlJobHelper.log("全量从钉钉同步部门和用户信息开始");
        try {
            String deptRootId = sysConfigService.selectConfigByKey("sys.dept.rootId");
            Long rootId = NumberUtil.parseLong(deptRootId, 1L);
            log.info("获取钉钉上所有的部门信息:根部门ID={}", rootId);
            boolean syncDeptFromDingtalk = sysDeptService.syncDeptFromDingtalk(rootId);
            if (syncDeptFromDingtalk) {
                XxlJobHelper.log("全量同步部门信息成功");
            } else {
                XxlJobHelper.log("全量同步部门信息失败");
            }
        } catch (Exception e) {
            log.error("全量同步部门信息失败", e);
            XxlJobHelper.log("全量同步部门信息失败, {}", ExceptionUtil.stacktraceToString(e));
        }

        log.info("全量同步用户信息任务开始");
        XxlJobHelper.log("全量同步用户信息任务开始");
        try {
            userService.syncUserFromDingtalk(null);
            XxlJobHelper.log("全量同步用户信息成功");
            XxlJobHelper.handleSuccess();
        } catch (Exception e) {
            log.error("全量同步用户信息失败", e);
            XxlJobHelper.log("全量同步用户信息失败, {}", ExceptionUtil.stacktraceToString(e));
            XxlJobHelper.handleFail("全量同步用户信息任务错误结束");
        }

        log.info("全量从钉钉同步部门和用户信息结束");
        XxlJobHelper.log("全量从钉钉同步部门和用户信息结束");

    }
}

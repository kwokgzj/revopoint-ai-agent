/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkUserTest.java
 *   @brief 钉钉用户获取功能测试
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-27   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system;

import cn.hutool.json.JSONUtil;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.revopoint.ai.agent.bmsys.AiAgentBmsysApplication;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkUserService;
import com.revopoint.ai.agent.bmsys.system.service.UserSyncService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * 钉钉用户获取功能测试
 *
 * @author zhangjian
 * @date 2025/03/27 14:22
 **/
@SpringBootTest(classes = AiAgentBmsysApplication.class)
public class DingtalkUserSessionTest {

    @Resource
    DingtalkUserService dingtalkUserService;

    @Resource
    UserSyncService userSyncService;


    @Test
    public void testGetAllUserFromDingtalk() {
        List<OapiV2UserListResponse.ListUserResponse> allUserInDept = dingtalkUserService.getAllUserInDept(1L);
        System.out.println(allUserInDept.size());
        System.out.println(JSONUtil.toJsonStr(allUserInDept));
    }

    @Test
    public void testSyncUserFromDingtalk() {
        userSyncService.syncUserFromDingtalk(1L);
        System.out.println("同步成功");
    }

}

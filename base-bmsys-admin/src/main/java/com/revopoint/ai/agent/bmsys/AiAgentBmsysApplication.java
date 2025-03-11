/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file CloudBmsysApplication.java
 *   @brief 云服务后台管理Web启动入口
 *
 *   @author Jian Zhang
 *   @version 1.0.0
 *   @date 2024-08-01
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-01   | 1.0.0      | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;

/**
 * 云服务后台管理Web启动入口
 *z
 * @author Jian Zhang
 * @date 2024/08/01 13:36
 **/
@SpringBootApplication
public class AiAgentBmsysApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(AiAgentBmsysApplication.class);
        // 记录启动步骤
        application.setApplicationStartup(new BufferingApplicationStartup(2048));
        application.run(args);
        System.out.println("(๑◔‿◔๑) AI Agent后台管理启动成功");
    }

}

/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file VersionController.java
 *   @brief 版本号控制器
 *
 *   @author Jian Zhang
 *   @version 1.0.0
 *   @date 2024-08-15
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-15   | 1.0.0      | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.web.controller;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 版本号控制器
 *
 * @author Jian Zhang
 * @date 2024/08/15 10:41
 **/
@Slf4j
@RestController
public class VersionController {

    @Value("${CLOUD_VERSION:0.0.0.000}")
    private String CLOUD_VERSION;

    @PostConstruct
    public void init() {
        // 打印版本号信息
        log.info("\n" +
                "  ____\n" +
                " | __ ) _ __ ___  ___ _   _ ___\n" +
                " |  _ \\| '_ ` _ \\/ __| | | / __|\n" +
                " | |_) | | | | | \\__ \\ |_| \\__ \\\n" +
                " |____/|_| |_| |_|___/\\__, |___/\n" +
                "                      |___/        \n" +
                "\ncloud version: {}", CLOUD_VERSION);
    }

    @GetMapping("/cloud-version")
    public String getVersion() {
        log.info("cloud version: {}", CLOUD_VERSION);
        return CLOUD_VERSION;
    }
}

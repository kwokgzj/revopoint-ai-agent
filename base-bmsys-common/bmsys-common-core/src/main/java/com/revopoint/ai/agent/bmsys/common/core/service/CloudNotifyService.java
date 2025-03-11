/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file CloudNotifyService.java
 *   @brief C端通知服务
 *
 *   @author Jian Zhang
 *   @version 1.0.0
 *   @date 2024-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-06   | 1.0.0      | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.common.core.service;

import org.springframework.scheduling.annotation.Async;

/**
 * C端通知服务
 *
 * @author Jian Zhang
 * @date 2024/08/06 11:02
 **/
public interface CloudNotifyService {

    /**
     * 配置更新
     *
     * @param configKey
     */
    void configUpdate(String configKey);


    /**
     * 地区更新
     *
     * @param areaCode
     */
    void areaUpdate(String areaCode);


}

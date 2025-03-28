/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkService.java
 *   @brief 钉钉通用方法接口 如accessToken管理
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-25
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-25   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dingtalk.service;

/**
 * 钉钉通用方法接口 如accessToken管理
 *
 * @author zhangjian
 * @date 2025/03/25 14:14
 **/
public interface DingtalkService {

    /**
     * 获取accessToken【从缓存获取】
     *
     * @return
     */
    String getAccessToken();

    /**
     * 获取accessToken【刷新并获取】
     *
     * @return
     */
    String refreshAndGetAccessToken();

}

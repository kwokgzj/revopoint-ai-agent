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

import com.revopoint.ai.agent.bmsys.system.dingtalk.config.DingtalkProperties;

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

    /**
     * 获取钉钉登录授权地址
     *
     * @param redirectUrl  登录获取免登录码的地址
     * @return
     */
    String getDingtalkLoginUrl(String redirectUrl);


    /**
     * 获取钉钉配置
     * @return
     */
    DingtalkProperties getDingtalkProperties();
}

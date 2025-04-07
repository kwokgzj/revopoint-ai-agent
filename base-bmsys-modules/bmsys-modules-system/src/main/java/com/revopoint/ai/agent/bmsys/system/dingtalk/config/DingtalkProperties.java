/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkProperties.java
 *   @brief 钉钉配置的属性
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


package com.revopoint.ai.agent.bmsys.system.dingtalk.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 钉钉配置的属性
 *
 * @author zhangjian
 * @date 2025/03/25 14:18
 **/
@Data
@Component
@ConfigurationProperties(prefix = "dingtalk")
public class DingtalkProperties {

    /**
     * 钉钉的APP Key
     */
    private String appKey;

    /**
     * 钉钉的APP Secret
     */
    private String appSecret;

    /**
     * 钉钉登录时，接收code回调的地址
     */
    private String loginPage;

}

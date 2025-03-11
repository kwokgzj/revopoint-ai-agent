/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UpdateNotifyProperties.java
 *   @brief 配置更新通知配置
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


package com.revopoint.ai.agent.bmsys.common.core.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 配置更新通知配置
 *
 * @author Jian Zhang
 * @date 2024/08/06 10:37
 **/
@Data
@ConfigurationProperties(prefix = "revopoint.notify")
public class UpdateNotifyProperties {

    /**
     * 签名密钥
     */
    private String apiSecret;

    /**
     * 全局配置更新通知地址
     */
    private String configUpdateNotify;


    /**
     * 地区信息更新通知地址
     */
    private String areaUpdateNotify;
}

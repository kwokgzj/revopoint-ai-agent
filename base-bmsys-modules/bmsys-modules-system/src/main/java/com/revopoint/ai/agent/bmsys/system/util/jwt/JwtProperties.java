/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JwtProperties.java
 *   @brief Jwt配置属性
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-28
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-28   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.util.jwt;

import lombok.Data;

/**
 * Jwt配置属性
 *
 * @author zhangjian
 * @date 2025/04/28 11:00
 **/
@Data
public class JwtProperties {

    /**
     * 公钥内容（Base64编码）
     */
    private String publicKey;

    /**
     * 私钥内容（Base64编码）
     */
    private String privateKey;


    /**
     * 默认过期时间（毫秒），默认24小时
     */
    private long defaultExpireTime = 24 *60 * 60 * 1000;

    /**
     * 默认受众，用于验证令牌的预期接收者
     */
    private String defaultAudience = "revopoint-agent-system";
}
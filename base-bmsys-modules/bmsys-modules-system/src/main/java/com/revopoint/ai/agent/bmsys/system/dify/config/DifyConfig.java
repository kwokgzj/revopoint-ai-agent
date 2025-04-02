/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifyConfig.java
 *   @brief Dify的相关配置
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-31
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-31   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dify.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Dify的相关配置
 *
 * @author zhangjian
 * @date 2025/03/31 11:14
 **/
@Data
@Component
@ConfigurationProperties(prefix = "dify")
public class DifyConfig {

    /**
     * dify API 的基础地址
     */
    private String baseApiUrl;

    /**
     * dify WEB 的基础地址
     */
    private String baseWebUrl;

    /**
     * 默认初始的那个工作空间ID【dify鉴权使用】
     */
    private String defaultWorkSpaceId;

    /**
     * 管理员API Key【dify的ADMIN_API_KEY变量值】
     */
    private String adminApiKey;

    /**
     * 对话的加密秘钥
     */
    private String chatAesKey;

}

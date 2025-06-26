/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ClientConfigVo.java
 *   @brief 客户端配置项
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-26
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-06-26   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.domain.llmmodel.vo;

import lombok.Data;

/**
 * 客户端配置项
 *
 * @author zhangjian
 * @date 2025/06/26 17:36
 **/
@Data
public class ClientConfigVo {

    /**
     * 参数键名
     */
    private String configKey;
    /**
     * 参数名称
     */
    private String configName;
    /**
     * 参数键值
     */
    private String configValue;
    /**
     * 备注
     */
    private String remark;

}

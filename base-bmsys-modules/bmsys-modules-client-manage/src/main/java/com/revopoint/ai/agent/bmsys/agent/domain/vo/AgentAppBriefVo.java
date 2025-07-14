/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file AgentChatVo.java
 *   @brief Agent简要信息Vo
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-05-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-05-07   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.agent.domain.vo;

import lombok.Data;

/**
 * Agent简要信息Vo
 *
 * @author zhangjian
 * @date 2025/05/07 14:17
 **/
@Data
public class AgentAppBriefVo {

    /**
     * APPID
     */
    private String appId;


    /**
     * 名称
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 链接
     */
    private String url;

    /**
     * 类型：link-链接类型
     */
    private String type;

    /**
     * logo
     */
    private String logo;

    /**
     * 备注
     */
    private String remark;

    /**
     * token传递的参数名，默认client_token
     */
    private String tokenParamKey;


}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkLoginBo.java
 *   @brief 钉钉登录的bo
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-02
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-02   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.domain.bo;

import lombok.Data;

import java.io.Serializable;

/**
 * 钉钉登录的bo
 *
 * @author zhangjian
 * @date 2025/04/02 16:01
 **/
@Data
public class DingtalkLoginBo implements Serializable {

    /**
     * 钉钉登录的授权code
     */
    private String code;

    /**
     * 回调的state
     */
    private String state;

    /**
     * 登录成功后需要调整的页面地址
     */
    private String redirect;
}

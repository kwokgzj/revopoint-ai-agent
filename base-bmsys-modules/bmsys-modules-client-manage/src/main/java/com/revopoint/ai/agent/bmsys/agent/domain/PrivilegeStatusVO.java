/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file PrivilegeStatusVO.java
 *   @brief 应用权限状态VO
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-08-12
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-08-12   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.agent.domain;

import lombok.Data;

/**
 * 应用权限状态VO
 *
 * @author zhangjian
 * @date 2025/08/12 09:27
 **/
@Data
public class PrivilegeStatusVO {

    /**
     * 用户权限，Y-有权限使用，N-无权限使用
     */
    private String userPrivilege;

}

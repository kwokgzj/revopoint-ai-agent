/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserSyncService.java
 *   @brief 用户同步服务
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-27   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.service;

import org.springframework.transaction.annotation.Transactional;

/**
 * 用户同步服务
 *
 * @author zhangjian
 * @date 2025/03/27 15:44
 **/
public interface UserSyncService {


    @Transactional(rollbackFor = Exception.class)
    void syncUserFromDingtalk(Long deptId);
}

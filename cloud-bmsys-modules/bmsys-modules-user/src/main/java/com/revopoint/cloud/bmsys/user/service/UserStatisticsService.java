/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserStatistics.java
 *   @brief
 *
 *   @author Jian Zhang
 *   @version
 *   @date 2024-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-06   |       | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.cloud.bmsys.user.service;

import com.revopoint.cloud.bmsys.user.domain.vo.UserCountStatisticsVo;

/**
 * @author Jian Zhang
 * @date 2024/08/06 17:41
 **/
public interface UserStatisticsService {
    /**
     * 统计用户数量
     *
     * @return
     */
    UserCountStatisticsVo countUser();
}

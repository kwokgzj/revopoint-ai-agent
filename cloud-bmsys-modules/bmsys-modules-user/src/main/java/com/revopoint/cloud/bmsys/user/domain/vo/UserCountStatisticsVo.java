/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserStatisticsVo.java
 *   @brief 用户数量统计响应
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


package com.revopoint.cloud.bmsys.user.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户数量统计响应
 *
 * @author Jian Zhang
 * @date 2024/08/06 17:40
 **/
@Data
public class UserCountStatisticsVo implements Serializable {

    /**
     * 用户总数据
     */
    private String totalUserCount;



}

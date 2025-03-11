/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file AreaNameService.java
 *   @brief 地区名称服务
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


package com.revopoint.ai.agent.bmsys.common.core.service;

/**
 * 地区名称服务
 *
 * @author Jian Zhang
 * @date 2024/08/06 16:35
 **/
public interface AreaNameService {

    /**
     * 通过地区码获取地区名称
     *
     * @param areaCode
     * @return
     */
    String getAreaName(String areaCode);

}

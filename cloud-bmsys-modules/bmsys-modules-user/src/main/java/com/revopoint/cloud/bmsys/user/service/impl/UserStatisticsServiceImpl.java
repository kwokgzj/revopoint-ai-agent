/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserStatisticsImpl.java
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


package com.revopoint.cloud.bmsys.user.service.impl;

import cn.hutool.json.JSONObject;
import com.revopoint.cloud.bmsys.user.domain.vo.UserCountStatisticsVo;
import com.revopoint.cloud.bmsys.user.mapper.UserInfoMapper;
import com.revopoint.cloud.bmsys.user.service.UserStatisticsService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Jian Zhang
 * @date 2024/08/06 17:42
 **/
@Service
@Slf4j
public class UserStatisticsServiceImpl implements UserStatisticsService {

    @Resource
    UserInfoMapper userInfoMapper;

    /**
     * 统计用户数量
     *
     * @return
     */
    @Override
    public UserCountStatisticsVo countUser() {
        List<JSONObject> jsonObjects = userInfoMapper.countByDZone();
        log.info("countByDZone:{}", jsonObjects);
        return null;
    }
}

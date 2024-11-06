/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserStatisticsController.java
 *   @brief 用户数据统计相关接口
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


package com.revopoint.cloud.bmsys.user.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.revopoint.cloud.bmsys.common.core.domain.R;
import com.revopoint.cloud.bmsys.common.web.core.BaseController;
import com.revopoint.cloud.bmsys.user.domain.vo.UserCountStatisticsVo;
import com.revopoint.cloud.bmsys.user.service.UserStatisticsService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户数据统计相关接口
 *
 * @author Jian Zhang
 * @date 2024/08/06 17:39
 **/
@RestController
@RequestMapping("/user/statistics")
public class UserStatisticsController extends BaseController {

    @Resource
    UserStatisticsService userStatisticsService;

    /**
     * 统计用户数量
     *
     * @return
     */
    @SaCheckLogin
    @GetMapping("/count")
    public R<UserCountStatisticsVo> count() {
        return R.ok(userStatisticsService.countUser());
    }

}

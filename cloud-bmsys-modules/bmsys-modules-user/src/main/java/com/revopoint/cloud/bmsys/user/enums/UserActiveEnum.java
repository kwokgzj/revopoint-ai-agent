/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserActiveEnum.java
 *   @brief 用户活动类型
 *
 *   @author Jian Zhang
 *   @version 1.0.0
 *   @date 2024-07-25
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-07-25   | 1.0.0      | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.cloud.bmsys.user.enums;

import lombok.Getter;

import java.io.Serializable;

/**
 * 用户活动类型
 *
 * @author Jian Zhang
 * @date 2024/07/25 10:54
 **/
@Getter
public enum UserActiveEnum implements Serializable {
    /**
     * 动作类型，SI-登录，SO-登出，RE-注册，CP-修改密码，RP-重置密码，AC-激活设备，UR-注销账号
     */
    LOGIN("SI", "登录"),
    LOGOUT("SO", "登出"),
    REGISTER("RE", "注册账号"),
    CHANGE_PWD("CP", "修改密码"),
    RESET_PWD("RP", "重置密码"),
    ACTIVE_DEVICE("AC", "激活设备"),
    UN_REGISTER("UR", "注销账号")
    ;

    UserActiveEnum(String actType, String defaultActDesc) {
        this.actType = actType;
        this.defaultActDesc = defaultActDesc;
    }

    /**
     * 活动类型码
     */
    private String actType;

    /**
     * 默认活动描述
     */
    private String defaultActDesc;
}

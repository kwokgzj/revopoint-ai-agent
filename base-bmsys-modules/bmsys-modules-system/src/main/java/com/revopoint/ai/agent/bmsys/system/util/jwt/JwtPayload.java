/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JwtUserInfo.java
 *   @brief Jwt中用户信息
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-28
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-28   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.util.jwt;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * Jwt中的载荷
 *
 * @author zhangjian
 * @date 2025/04/28 10:40
 **/
@Data
public class JwtPayload implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 签发者，指这个jwt是由哪个系统签发的
     */
    private String iss;

    /**
     * 签发受众，指这个jwt是发给哪个系统的
     */
    private String aud;

    /**
     * jwt过期时间，秒级时间戳
     */
    private Long exp;

    /**
     * 系统内唯一的用户ID
     */
    private String userId;

    /**
     * 钉钉上的工号（注意，只有正式员工才有，临时员工可能为空）
     */
    private String jobNumber;

    /**
     * 用户的真实姓名
     */
    private String userName;


    /**
     * 授权信息
     */
    private List<String> permissions;

}

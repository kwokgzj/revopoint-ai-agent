/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkUserService.java
 *   @brief 钉钉用户服务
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


package com.revopoint.ai.agent.bmsys.system.dingtalk.service;

import com.aliyun.dingtalkcontact_1_0.models.GetUserResponseBody;
import com.dingtalk.api.response.OapiV2UserListResponse;

import java.util.List;

/**
 * 钉钉用户服务
 *
 * @author zhangjian
 * @date 2025/03/27 13:34
 **/
public interface DingtalkUserService {

    /**
     * 获取某个部门下的用户（不会递归查询）
     *
     * @param deptId 部门ID
     * @return
     */
    List<OapiV2UserListResponse.ListUserResponse> getUserInDept(Long deptId);


    /**
     * 获取某个部门与其所有子部门的用户（递归查询）
     *
     * @param deptId 部门ID
     * @return
     */
    List<OapiV2UserListResponse.ListUserResponse> getAllUserInDept(Long deptId);


    /**
     * 通过免登码获取用户信息
     *
     * @param authCode
     * @return
     */
    GetUserResponseBody getUserByAuthCode(String authCode);


}

/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkDeptService.java
 *   @brief 钉钉部门信息的服务器接口
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-25
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-25   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dingtalk.service;

import com.revopoint.ai.agent.bmsys.system.domain.SysDept;

import java.util.List;

/**
 * 钉钉部门信息的服务器接口
 *
 * @author zhangjian
 * @date 2025/03/25 14:08
 **/
public interface DingtalkDeptService {

    /**
     * 获取钉钉上所有的部门信息
     *
     * @return 部门信息列表
     * @throws Exception
     */
    List<SysDept> getAllDepartmentList();


    /**
     * 获取某个部门下的所有部门信息
     *
     * @param deptId
     * @return
     * @throws Exception
     */
    List<SysDept> getAllDepartmentList(Long deptId);

}

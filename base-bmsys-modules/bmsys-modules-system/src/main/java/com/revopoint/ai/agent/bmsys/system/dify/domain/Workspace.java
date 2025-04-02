/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file Workspace.java
 *   @brief dify工作空间信息
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-31
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-31   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dify.domain;

import lombok.Data;

/**
 * dify工作空间信息
 * 工作区实体类，表示一个用户工作空间
 * 对应JSON数据结构中的workspaces数组元素
 *
 * @author zhangjian
 * @date 2025/03/31 11:33
 **/
@Data
public class Workspace {

    /**
     * 工作区唯一标识符
     * 对应JSON字段: id (示例值: "8a215a80-1044-41f3-958d-eb05d1fd0152")
     */
    private String id;

    /**
     * 工作区名称
     * 对应JSON字段: name (示例值: "zhangjian's Workspace")
     */
    private String name;

    /**
     * 工作区套餐计划类型
     * 可能值: "basic"(基础版), "pro"(专业版), "enterprise"(企业版)等
     * 对应JSON字段: plan (示例值: "basic")
     */
    private String plan;

    /**
     * 工作区状态
     * 可能值: "normal"(正常), "disabled"(已禁用), "expired"(已过期)等
     * 对应JSON字段: status (示例值: "normal")
     */
    private String status;

    /**
     * 工作区创建时间戳(Unix时间戳，单位秒)
     * 对应JSON字段: created_at (示例值: 1741399934)
     * 注意: JSON中使用下划线命名，Java字段使用驼峰命名
     */
    private Long createdAt;

    /**
     * 标识是否为当前使用的工作区
     * 对应JSON字段: current (示例值: true)
     */
    private Boolean current;
}

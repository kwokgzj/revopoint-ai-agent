/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file App.java
 *   @brief dify的APP简要信息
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

import java.util.List;

/**
 * dify的APP简要信息
 *
 * @author zhangjian
 * @date 2025/03/31 14:38
 **/
@Data
public class App {


    /**
     * 应用唯一标识
     */
    private String id;

    /**
     * 应用名称
     */
    private String name;

    /**
     * 应用描述
     */
    private String description;

    /**
     * 应用模式
     * 可能值:
     *  - advanced-chat
     *  - workflow
     *  - chat
     *  - completion
     *  - agent-chat
     */
    private String mode;

    /**
     * 图标类型
     * 示例值: "emoji"表示表情符号
     */
    private String iconType;

    /**
     * 图标内容
     * 示例值: "🤖"表示机器人表情
     */
    private String icon;

    /**
     * 图标背景色
     * 示例值: "#FFEAD5"表示浅橙色
     */
    private String iconBackground;

    /**
     * 图标URL（null表示无自定义图标URL）
     */
    private String iconUrl;

    /**
     * 是否使用应用图标作为回答图标
     */
    private Boolean useIconAsAnswerIcon;

    /**
     * 创建者ID
     */
    private String createdBy;

    /**
     * 创建时间戳(Unix时间戳，单位秒)
     */
    private Long createdAt;

    /**
     * 最后更新者ID
     */
    private String updatedBy;

    /**
     * 最后更新时间戳(Unix时间戳，单位秒)
     */
    private Long updatedAt;

}

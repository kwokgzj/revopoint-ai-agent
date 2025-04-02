/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file App.java
 *   @brief Dify的app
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
 * Dify的app信息
 *
 * @author zhangjian
 * @date 2025/03/31 13:08
 **/
@Data
public class AppInfo {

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
     */
    private String iconType;

    /**
     * 图标内容
     */
    private String icon;

    /**
     * 图标背景色
     */
    private String iconBackground;

    /**
     * 图标URL
     */
    private String iconUrl;

    /**
     * 是否启用网站访问
     */
    private Boolean enableSite;

    /**
     * 是否启用API访问
     */
    private Boolean enableApi;

    /**
     * 站点配置信息
     */
    private Site site;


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


    /**
     * 站点配置静态内部类
     */
    @Data
    public static class Site {
        /**
         * 访问令牌
         */
        private String accessToken;

        /**
         * 站点代码
         */
        private String code;

        /**
         * 站点标题
         */
        private String title;

        /**
         * 图标类型
         */
        private String iconType;

        /**
         * 图标内容
         */
        private String icon;

        /**
         * 图标背景色
         */
        private String iconBackground;

        /**
         * 图标URL
         */
        private String iconUrl;

        /**
         * 站点描述
         */
        private String description;

        /**
         * 默认语言
         */
        private String defaultLanguage;

        /**
         * 聊天颜色主题
         */
        private String chatColorTheme;

        /**
         * 是否反转聊天颜色主题
         */
        private Boolean chatColorThemeInverted;

        /**
         * 自定义域名
         */
        private String customizeDomain;

        /**
         * 版权信息
         */
        private String copyright;

        /**
         * 隐私政策
         */
        private String privacyPolicy;

        /**
         * 自定义免责声明
         */
        private String customDisclaimer;

        /**
         * 自定义令牌策略
         */
        private String customizeTokenStrategy;

        /**
         * 是否公开提示词
         */
        private Boolean promptPublic;

        /**
         * 应用基础URL
         */
        private String appBaseUrl;

        /**
         * 是否显示工作流步骤
         */
        private Boolean showWorkflowSteps;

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


}

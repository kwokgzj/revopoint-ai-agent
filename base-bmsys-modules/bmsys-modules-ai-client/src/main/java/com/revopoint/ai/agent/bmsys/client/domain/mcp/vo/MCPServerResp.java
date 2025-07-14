package com.revopoint.ai.agent.bmsys.client.domain.mcp.vo;

import lombok.Data;

import java.util.List;

/**
 * MCPServerResp
 */
@Data
public class MCPServerResp {
    /**
     * 调用MCP服务的token，调用MCP时放到请求头：x-revopoint-mcp-auth中
     */
    private String mcpToken;
    /**
     * 服务列表
     */
    private List<MCPServerItem> servers;


    /**
     * McpServerItem
     */
    @Data
    public static class MCPServerItem {
        /**
         * 服务地址，http方式专属，mcp服务地址
         */
        private String baseUrl;
        /**
         * 命令，stdio专属，枚举：npx、uvx
         */
//        private String command;
        /**
         * 命令参数，stdio专属
         */
//        private List<String> commandArgs;
        /**
         * 短服务描述，可以包含多个段落，用于详细说明该扩展的功能、使用场景和特色功能，Markdown 格式
         */
        private String description;
        /**
         * 服务名称，该扩展的功能简述
         */
        private String displayName;
        /**
         * logo图标，图标地址
         */
        private String icon;
        /**
         * 长描述，markdown格式字符
         */
        private String longDescription;
        /**
         * 服务ID，服务标识，权限控制与验证依赖此字段
         */
        private String name;
        /**
         * 服务包名，stdio专属，用于客户端预先加载,如jina-ai-mcp
         */
//        private String packageName;
        /**
         * 服务包下载地址，dxt专属，不为空则需要下载此服务包
         */
        private String packageUrl;
        /**
         * 平台架构，如：universal、x86_64、aarch64、i686
         */
        private String platformArch;
        /**
         * 平台系统，如universal、windows、darwin、linux
         */
        private String platformos;
        /**
         * 服务类型，服务类型
         */
        private String type;
        /**
         * 版本号，版本号
         */
        private String version;
    }
}
package com.revopoint.ai.agent.bmsys.mcp.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.mcp.domain.McpServer;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 * MCP Server视图对象 mcp_server
 *
 * @author Jian Zhang
 * @date 2025-07-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = McpServer.class)
public class McpServerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID，雪花算法生成
     */
    @ExcelProperty(value = "主键ID，雪花算法生成")
    private Long id;

    /**
     * 服务ID，权限控制与验证依赖此字段
     */
    @ExcelProperty(value = "服务ID，权限控制与验证依赖此字段")
    private String name;

    /**
     * 服务名称
     */
    @ExcelProperty(value = "服务名称")
    private String displayName;

    /**
     * logo图标地址
     */
    @ExcelProperty(value = "logo图标地址")
    private String icon;

    /**
     * 短服务描述，Markdown格式
     */
    @ExcelProperty(value = "短服务描述，Markdown格式")
    private String description;

    /**
     * 长描述，Markdown格式
     */
    @ExcelProperty(value = "长描述，Markdown格式")
    private String longDescription;

    /**
     * 服务类型：stdio-本地，sse-SSE，streamableHttp-streamableHttp，dxt-DXT格式的离线包
     */
    @ExcelProperty(value = "服务类型：stdio-本地，sse-SSE，streamableHttp-streamableHttp，dxt-DXT格式的离线包")
    private String type;

    /**
     * stdio专属命令：npx、uvx
     */
    @ExcelProperty(value = "stdio专属命令：npx、uvx")
    private String command;

    /**
     * stdio专属服务包名，如jina-ai-mcp
     */
    @ExcelProperty(value = "stdio专属服务包名，如jina-ai-mcp")
    private String packageName;

    /**
     * dxt专属服务包下载地址
     */
    @ExcelProperty(value = "dxt专属服务包下载地址")
    private String packageUrl;

    /**
     * stdio专属命令参数，双竖线||分割
     */
    @ExcelProperty(value = "stdio专属命令参数，双竖线||分割")
    private String commandArgs;

    /**
     * http方式专属mcp服务地址
     */
    @ExcelProperty(value = "http方式专属mcp服务地址")
    private String baseUrl;

    /**
     * 版本号
     */
    @ExcelProperty(value = "版本号")
    private String version;

    /**
     * 平台系统：universal、windows、darwin、linux
     */
    @ExcelProperty(value = "平台系统：universal、windows、darwin、linux")
    private String platformOs;

    /**
     * 平台架构：universal、x86_64、aarch64、i686
     */
    @ExcelProperty(value = "平台架构：universal、x86_64、aarch64、i686")
    private String platformArch;

    /**
     * 状态：N-正常，D-禁用
     */
    @ExcelProperty(value = "状态：N-正常，D-禁用")
    private String status;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;

    /**
     * 部门权限列表
     */
    private Collection<Long> departmentPrivileges;

    /**
     * 个人权限列表
     */
    private Collection<Long> personalPrivileges;

}

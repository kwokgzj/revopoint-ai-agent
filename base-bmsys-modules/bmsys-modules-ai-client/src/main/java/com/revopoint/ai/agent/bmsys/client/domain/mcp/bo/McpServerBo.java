package com.revopoint.ai.agent.bmsys.client.domain.mcp.bo;

import com.revopoint.ai.agent.bmsys.client.domain.McpServer;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.ai.agent.bmsys.common.core.validate.*;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * MCP Server业务对象 mcp_server
 *
 * @author Jian Zhang
 * @date 2025-07-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = McpServer.class, reverseConvertGenerate = false)
public class McpServerBo extends BaseEntity {

    /**
     * 主键ID，雪花算法生成
     */
    @NotNull(message = "主键ID，雪花算法生成不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 服务ID，权限控制与验证依赖此字段
     */
    @NotBlank(message = "服务ID，权限控制与验证依赖此字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 服务名称
     */
    @NotBlank(message = "服务名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String displayName;

    /**
     * logo图标地址
     */
    private String icon;

    /**
     * 短服务描述，Markdown格式
     */
    private String description;

    /**
     * 长描述，Markdown格式
     */
    private String longDescription;

    /**
     * 服务类型：stdio-本地，sse-SSE，streamableHttp-streamableHttp，dxt-DXT格式的离线包
     */
    @NotBlank(message = "服务类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * stdio专属命令：npx、uvx
     */
    private String command;

    /**
     * stdio专属服务包名，如jina-ai-mcp
     */
    private String packageName;

    /**
     * dxt专属服务包下载地址
     */
    private String packageUrl;

    /**
     * stdio专属命令参数，双竖线||分割
     */
    private String commandArgs;

    /**
     * http方式专属mcp服务地址
     */
    private String baseUrl;

    /**
     * 版本号
     */
    private String version;

    /**
     * 平台系统：universal、windows、darwin、linux
     */
    @NotBlank(message = "平台系统：universal、windows、darwin、linux不能为空", groups = { AddGroup.class, EditGroup.class })
    private String platformOs;

    /**
     * 平台架构：universal、x86_64、aarch64、i686
     */
    @NotBlank(message = "平台架构：universal、x86_64、aarch64、i686不能为空", groups = { AddGroup.class, EditGroup.class })
    private String platformArch;

    /**
     * 状态：N-正常，D-禁用
     */
    @NotBlank(message = "状态：N-正常，D-禁用不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}

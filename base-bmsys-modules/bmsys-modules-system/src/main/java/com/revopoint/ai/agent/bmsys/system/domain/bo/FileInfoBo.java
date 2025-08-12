/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file FileInfoBo.java
 *   @brief 文件信息业务对象
 *
 *   @author AI Assistant
 *   @version 1.0.0
 *   @date 2025-01-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-01-27   | 1.0.0      | AI Assistant | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 文件信息业务对象
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@Data
public class FileInfoBo {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 文件原始名称
     */
    @NotBlank(message = "文件原始名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileName;

    /**
     * minio上文件路径
     */
    @NotBlank(message = "文件路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private String filePath;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * 内部文件链接
     */
    private String internalUrl;

    /**
     * 外部文件链接
     */
    private String externalUrl;

    /**
     * 上传者ID
     */
    private Long userId;

    /**
     * 文件状态，N-正常，D-已删除
     */
    private String status;

    /**
     * 客户端类型：C-客户端，B-管理端
     */
    private String clientType;

    /**
     * 创建时间
     */
    private Date createTime;
}



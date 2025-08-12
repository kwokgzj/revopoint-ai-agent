/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file FileInfo.java
 *   @brief 文件信息实体类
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

package com.revopoint.ai.agent.bmsys.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 文件信息实体类
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@Data
@TableName("file_info")
public class FileInfo  {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 文件原始名称
     */
    private String fileName;

    /**
     * minio上文件路径
     */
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
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;


}



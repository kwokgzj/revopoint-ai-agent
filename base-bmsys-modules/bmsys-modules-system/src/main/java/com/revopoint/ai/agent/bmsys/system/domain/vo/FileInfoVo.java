/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file FileInfoVo.java
 *   @brief 文件信息视图对象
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

package com.revopoint.ai.agent.bmsys.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 文件信息视图对象
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@Data
@ExcelIgnoreUnannotated
public class FileInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 文件原始名称
     */
    @ExcelProperty(value = "文件原始名称")
    private String fileName;

    /**
     * minio上文件路径
     */
    @ExcelProperty(value = "文件路径")
    private String filePath;

    /**
     * 文件大小，单位字节
     */
    @ExcelProperty(value = "文件大小")
    private Long fileSize;

    /**
     * 内部文件链接
     */
    @ExcelProperty(value = "内部文件链接")
    private String internalUrl;

    /**
     * 外部文件链接
     */
    @ExcelProperty(value = "外部文件链接")
    private String externalUrl;

    /**
     * 上传者ID
     */
    @ExcelProperty(value = "上传者ID")
    private Long userId;

    /**
     * 文件状态
     */
    @ExcelProperty(value = "文件状态")
    private String status;

    /**
     * 客户端类型
     */
    @ExcelProperty(value = "客户端类型")
    private String clientType;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;
}



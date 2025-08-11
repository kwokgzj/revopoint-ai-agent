/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UploadFileVo.java
 *   @brief 上传文件成功的VO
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

import lombok.Data;

/**
 * 上传文件成功的VO
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@Data
public class UploadFileVo {
    /**
     * 外网链接
     */
    private String externalFileUrl;
    /**
     * 内网链接
     */
    private String internalFileUrl;
}
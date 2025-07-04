/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UploadFileVo.java
 *   @brief 上传文件成功的VO
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-07-04
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-04   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.domain.file;

import lombok.Data;

/**
 * 上传文件成功的VO
 *
 * @author zhangjian
 * @date 2025/07/04 14:23
 **/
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

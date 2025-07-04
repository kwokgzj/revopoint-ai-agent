/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ClientFileService.java
 *   @brief 客户端文件管理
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


package com.revopoint.ai.agent.bmsys.client.service;

import com.revopoint.ai.agent.bmsys.client.domain.file.UploadFileVo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 客户端文件管理
 *
 * @author zhangjian
 * @date 2025/07/04 14:15
 **/
public interface ClientFileService {
    /**
     * 上传文件
     *
     * @param file
     * @return
     */
    UploadFileVo uploadFile(MultipartFile file);
}

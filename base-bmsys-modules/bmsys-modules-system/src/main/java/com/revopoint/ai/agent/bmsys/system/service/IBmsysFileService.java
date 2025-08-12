/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file IBmsysFileService.java
 *   @brief Bmsys文件管理服务接口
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

package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import org.springframework.web.multipart.MultipartFile;

/**
 * Bmsys文件管理服务
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
public interface IBmsysFileService {
    /**
     * 上传文件
     *
     * @param file 上传的文件
     * @return 上传结果
     */
    UploadFileVo uploadFile(MultipartFile file);
}



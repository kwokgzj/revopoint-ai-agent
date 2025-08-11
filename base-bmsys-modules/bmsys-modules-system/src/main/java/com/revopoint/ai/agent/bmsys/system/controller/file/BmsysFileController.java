/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file BmsysFileController.java
 *   @brief Bmsys文件管理控制器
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

package com.revopoint.ai.agent.bmsys.system.controller.file;

import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import com.revopoint.ai.agent.bmsys.system.service.IBmsysFileService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Bmsys文件管理控制器
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@RestController
@RequestMapping("/system/file")
public class BmsysFileController extends BaseController {

    @Resource
    private IBmsysFileService bmsysFileService;

    /**
     * 上传文件
     *
     * @param file 上传的文件
     * @return 上传结果
     */
    @Log(title = "文件上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public R<UploadFileVo> uploadFile(@RequestParam("file") MultipartFile file) {
        UploadFileVo result = bmsysFileService.uploadFile(file);
        return R.ok(result);
    }
}

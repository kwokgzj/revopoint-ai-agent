/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ClientFileController.java
 *   @brief
 *
 *   @author yyc
 *   @version
 *   @date 2025-06-30
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-06-30   |       | yyc    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.revopoint.ai.agent.bmsys.client.domain.file.UploadFileVo;
import com.revopoint.ai.agent.bmsys.client.service.ClientFileService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.minio.service.MinioService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author yyc
 * @date 2025/06/30 10:46
 **/
@Slf4j
@RestController
@RequestMapping("/api/files")
public class ClientFileController {
    @Resource
    private MinioService minioService;

    @Resource
    ClientFileService clientFileService;

    /**
     * 接收上传的文件
     *
     * @param file
     * @return
     */
    @SaCheckLogin
    @PostMapping("/upload")
    public R<UploadFileVo> uploadFile(@RequestParam("file") MultipartFile file) {

        if (file == null) {
            throw new ServiceException("上传文件不能为空");
        }

        UploadFileVo result = clientFileService.uploadFile(file);

        return R.ok(result);
    }

}

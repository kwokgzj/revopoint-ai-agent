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


package com.revopoint.ai.agent.bmsys.client.controller;

import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.minio.service.MinioService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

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
    @PostMapping("/upload")
    public R<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        String objectName = minioService.uploadFile(file);
        Map<String, String> result = new HashMap<>();
        result.put("externalFileUrl", minioService.getExternalObjectUrl(objectName));
        result.put("internalFileUrl", minioService.getInternalObjectUrl(objectName));
        return R.ok(result);
    }

}

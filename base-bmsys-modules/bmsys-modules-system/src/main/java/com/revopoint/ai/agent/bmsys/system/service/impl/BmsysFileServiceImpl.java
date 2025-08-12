/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file BmsysFileServiceImpl.java
 *   @brief Bmsys文件管理服务实现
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

package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.minio.service.MinioService;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.domain.bo.FileInfoBo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import com.revopoint.ai.agent.bmsys.system.service.IBmsysFileService;
import com.revopoint.ai.agent.bmsys.system.service.IFileInfoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

/**
 * Bmsys文件管理服务实现
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@Slf4j
@Service
public class BmsysFileServiceImpl implements IBmsysFileService {

    @Resource
    MinioService minioService;

    @Resource
    IFileInfoService fileInfoService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UploadFileVo uploadFile(MultipartFile file) {
        // 构造上传路径
        String objectName = buildUploadPath(file);

        // 上传文件到MinIO
        minioService.uploadFile(file, objectName);

        // 构建返回结果
        UploadFileVo uploadFileVo = new UploadFileVo();
        uploadFileVo.setExternalFileUrl(minioService.getExternalObjectUrl(objectName));
        uploadFileVo.setInternalFileUrl(minioService.getInternalObjectUrl(objectName));

        // 保存文件记录到数据库
        saveFileRecord(file, objectName, uploadFileVo);

        return uploadFileVo;
    }

    /**
     * 保存文件记录到数据库
     *
     * @param file         上传的文件
     * @param filePath     文件路径
     * @param uploadFileVo 上传结果
     */
    private void saveFileRecord(MultipartFile file, String filePath, UploadFileVo uploadFileVo) {
        try {
            LoginUser loginUser = LoginHelper.getLoginUser();

            FileInfoBo fileInfoBo = new FileInfoBo();
            fileInfoBo.setFileName(file.getOriginalFilename());
            fileInfoBo.setFilePath(filePath);
            fileInfoBo.setFileSize(file.getSize());
            fileInfoBo.setInternalUrl(uploadFileVo.getInternalFileUrl());
            fileInfoBo.setExternalUrl(uploadFileVo.getExternalFileUrl());
            fileInfoBo.setUserId(loginUser.getUserId());
            fileInfoBo.setStatus("N"); // N-正常
            fileInfoBo.setClientType("C"); // C-客户端
            fileInfoBo.setCreateTime(new Date());

            fileInfoService.insertByBo(fileInfoBo);
            log.info("文件记录保存成功：{}", file.getOriginalFilename());
        } catch (Exception e) {
            log.error("保存文件记录失败：{}", e.getMessage(), e);
            // 这里可以选择是否抛出异常，如果抛出异常会回滚文件上传
            // throw new ServiceException("保存文件记录失败");
        }
    }

    /**
     * 构造文件上传路径
     * 路径格式：年月/日/UUID.文件后缀
     *
     * @param file 上传的文件
     * @return 文件路径
     */
    private String buildUploadPath(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();

        // 校验文件名
        if (StringUtils.isBlank(originalFilename)) {
            throw new ServiceException("文件名不能为空");
        }

        // 提取文件扩展名
        String fileExtension = getFileExtension(originalFilename);

        // 构造路径
        String datePath = DateUtil.format(DateUtil.date(), "yyyyMM/dd");
        String fileNameHash = IdUtil.randomUUID();

        return String.format("system-uploads/%s/%s.%s",
                datePath,
                fileNameHash,
                fileExtension
        );
    }

    /**
     * 安全地提取文件扩展名
     *
     * @param filename 文件名
     * @return 扩展名
     */
    private String getFileExtension(String filename) {
        if (StringUtils.isBlank(filename)) {
            return "";
        }

        int lastDotIndex = filename.lastIndexOf(".");
        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            return ""; // 无扩展名或以点结尾
        }

        return filename.substring(lastDotIndex + 1).toLowerCase();
    }
}



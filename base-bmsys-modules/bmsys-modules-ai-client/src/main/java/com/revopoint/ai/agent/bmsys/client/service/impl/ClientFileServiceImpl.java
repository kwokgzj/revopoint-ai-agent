/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ClientFileServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-07-04
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-04   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.revopoint.ai.agent.bmsys.system.domain.bo.FileInfoBo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import com.revopoint.ai.agent.bmsys.client.service.ClientFileService;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.minio.service.MinioService;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.service.IFileInfoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

/**
 * @author zhangjian
 * @date 2025/07/04 14:16
 **/
@Slf4j
@Service
public class ClientFileServiceImpl implements ClientFileService {

    @Resource
    MinioService minioService;

    @Resource
    IFileInfoService fileInfoService;

    /**
     * 上传文件
     *
     * @param file
     * @return
     */
    @Override
    public UploadFileVo uploadFile(MultipartFile file) {

        // 构造上传路径
        String objectName = buildUploadPath(file);

        // 上传文件
        minioService.uploadFile(file, objectName);

        UploadFileVo uploadFileVo = new UploadFileVo();
        uploadFileVo.setExternalFileUrl(minioService.getExternalObjectUrl(objectName));
        uploadFileVo.setInternalFileUrl(minioService.getInternalObjectUrl(objectName));

        // 保存记录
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
            fileInfoBo.setClientType("B"); // B-管理端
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
     * 路径格式：年月/日/用户ID/md5(文件名).文件后缀
     */
    private String buildUploadPath(MultipartFile file) {

        LoginUser loginUser = LoginHelper.getLoginUser();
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

        return String.format("client-uploads/%s/%s.%s",
                datePath,
                fileNameHash,
                fileExtension
        );
    }

    /**
     * 安全地提取文件扩展名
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

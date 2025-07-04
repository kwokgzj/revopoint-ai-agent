/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file MinioService.java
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


package com.revopoint.ai.agent.bmsys.common.minio.service;

import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.minio.config.MinioProperties;
import io.minio.*;
import io.minio.http.Method;
import io.minio.messages.DeleteError;
import io.minio.messages.DeleteObject;
import io.minio.messages.Item;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author yyc
 * @date 2025/06/30 10:00
 **/
@Slf4j
@RequiredArgsConstructor
public class MinioService {
    private final MinioClient minioClient;
    private final MinioProperties minioProperties;

    /**
     * 上传文件
     *
     * @param file 文件
     * @return 文件对象名称
     */
    public String uploadFile(MultipartFile file, String objectName) {
        try {
            // 上传文件到MinIO
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(minioProperties.getBucketName())
                    .object(objectName)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .build());
            log.info("File '{}' uploaded successfully", objectName);
        } catch (Exception e) {
            log.error("MINIO文件上传失败: {}", e.getMessage());
            throw new ServiceException("文件上传失败，请检查MinIO配置或网络连接");
        }
        return objectName;
    }

    /**
     * 获取文件外链
     *
     * @param objectName 文件对象名称
     * @param expires    过期时间（以秒为单位），默认7天
     * @return 文件外链
     */
    @SneakyThrows
    public String getFileUrl(String objectName, Integer expires) {
        expires = expires == null ? 7 * 24 * 3600 : expires;

        return minioClient.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder()
                .bucket(minioProperties.getBucketName())
                .object(objectName)
                .method(Method.GET)
                .expiry(expires, TimeUnit.SECONDS)
                .build());
    }

    /**
     * 下载文件
     *
     * @param objectName 文件对象名称
     * @return 文件流
     */
    @SneakyThrows
    public InputStream downloadFile(String objectName) {
        return minioClient.getObject(GetObjectArgs.builder()
                .bucket(minioProperties.getBucketName())
                .object(objectName)
                .build());
    }

    /**
     * 删除文件
     *
     * @param objectName 文件对象名称
     */
    @SneakyThrows
    public void deleteFile(String objectName) {
        minioClient.removeObject(RemoveObjectArgs.builder()
                .bucket(minioProperties.getBucketName())
                .object(objectName)
                .build());
        log.info("File '{}' deleted successfully", objectName);
    }

    /**
     * 批量删除文件
     *
     * @param objectNames 文件对象名称列表
     */
    @SneakyThrows
    public void deleteFiles(List<String> objectNames) {
        List<DeleteObject> deleteObjects = objectNames.stream()
                .map(DeleteObject::new)
                .collect(Collectors.toList());

        Iterable<Result<DeleteError>> results = minioClient.removeObjects(RemoveObjectsArgs.builder()
                .bucket(minioProperties.getBucketName())
                .objects(deleteObjects)
                .build());
        // 处理删除结果
        for (Result<DeleteError> result : results) {
            DeleteError error = result.get();
            log.error("Error deleting object {}: {}", error.objectName(), error.message());
        }

        log.info("Deleted {} files successfully", objectNames.size());
    }

    /**
     * 列出所有文件
     *
     * @return 文件对象名称列表
     */
    @SneakyThrows
    public List<String> listFiles() {
        List<String> fileNames = new ArrayList<>();
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder()
                .bucket(minioProperties.getBucketName())
                .build());

        for (Result<Item> result : results) {
            Item item = result.get();
            fileNames.add(item.objectName());
        }

        return fileNames;
    }

    /**
     * 文本内容上传
     *
     * @param content    文本内容
     * @param objectName 对象名称
     */
    @SneakyThrows
    public void uploadText(String content, String objectName) {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(content.getBytes())) {
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(minioProperties.getBucketName())
                    .object(objectName)
                    .stream(bais, bais.available(), -1)
                    .contentType("text/plain")
                    .build());
        }
        log.info("Text uploaded successfully as '{}'", objectName);
    }

    /**
     * 获取文件的外网访问URL
     */
    public String getExternalObjectUrl(String objectName) {
        String externalBaseUrl = minioProperties.getExternalBaseUrl();
        String bucketName = minioProperties.getBucketName();
        // 否则使用外网MinIO地址
        return externalBaseUrl + "/" + bucketName + "/" + objectName;
    }

    /**
     * 获取文件的内网网访问URL
     */
    public String getInternalObjectUrl(String objectName) {
        String internalBaseUrl = minioProperties.getInternalBaseUrl();
        String bucketName = minioProperties.getBucketName();
        // 否则使用外网MinIO地址
        return internalBaseUrl + "/" + bucketName + "/" + objectName;
    }
}

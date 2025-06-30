/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file MinioConfig.java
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


package com.revopoint.ai.agent.bmsys.common.minio.config;

import com.revopoint.ai.agent.bmsys.common.minio.service.MinioService;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * @author yyc
 * @date 2025/06/30 09:57
 **/
@Slf4j
@AutoConfiguration
@RequiredArgsConstructor
@EnableConfigurationProperties(MinioProperties.class)
public class MinioConfig {
    private final MinioProperties minioProperties;
    @Bean
    public MinioClient minioClient() throws Exception {
        // 创建MinioClient
        MinioClient minioClient = MinioClient.builder()
                .endpoint(minioProperties.getEndpoint())
                .credentials(minioProperties.getAccessKey(), minioProperties.getSecretKey())
                .build();

        // 检查bucket是否存在
        boolean bucketExists = minioClient.bucketExists(BucketExistsArgs.builder()
                .bucket(minioProperties.getBucketName())
                .build());

        if (!bucketExists) {
            // 创建bucket
            minioClient.makeBucket(MakeBucketArgs.builder()
                    .bucket(minioProperties.getBucketName())
                    .build());
            log.info("Bucket '{}' created successfully", minioProperties.getBucketName());
        } else {
            log.info("Bucket '{}' already exists", minioProperties.getBucketName());
        }

        return minioClient;
    }
    @Bean
    public MinioService minioService(MinioClient minioClient) throws Exception {
        return new MinioService(minioClient,minioProperties);
    }
}

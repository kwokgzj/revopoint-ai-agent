/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DifySecretUtil.java
 *   @brief dify对话秘钥生成工具
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-01
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-01   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.agent.utils;

import lombok.extern.slf4j.Slf4j;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * dify对话秘钥生成工具 - 不依赖hutool
 *
 * @author zhangjian
 * @date 2025/04/01 17:55
 **/
@Slf4j
public class DifySecretUtil {

    /**
     * 生成对话秘钥
     *
     * @param userId     用户ID
     * @param appId      智能体的appid
     * @param nickName   用户姓名
     * @param chatAesKey 加密秘钥
     * @return 加密后的base64字符串
     */
    public static String generateChatSecretKey(Long userId, String appId, String nickName, String chatAesKey) {
        try {
            // 对用户名进行Base64编码
            String encodedNickName = Base64.getEncoder().encodeToString(nickName.getBytes(StandardCharsets.UTF_8));

            // 构造明文
            String origin = String.format("%s@@%s@@%s@@%s", userId, appId, encodedNickName, System.currentTimeMillis() / 1000);
            log.info("秘钥明文: {}", origin);

            // 准备AES密钥
            byte[] keyBytes = chatAesKey.getBytes(StandardCharsets.UTF_8);
            // 确保密钥长度为16、24或32字节
            byte[] normalizedKey;
            if (keyBytes.length > 32) {
                normalizedKey = new byte[32];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, 32);
            } else if (keyBytes.length > 24) {
                normalizedKey = new byte[32];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, keyBytes.length);
            } else if (keyBytes.length > 16) {
                normalizedKey = new byte[24];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, keyBytes.length);
            } else {
                normalizedKey = new byte[16];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, Math.min(keyBytes.length, 16));
            }

            // 创建密钥规范
            SecretKeySpec secretKeySpec = new SecretKeySpec(normalizedKey, "AES");

            // 创建全零IV
            byte[] ivBytes = new byte[16];
            IvParameterSpec iv = new IvParameterSpec(ivBytes);

            // 初始化加密器
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec, iv);

            // 加密
            byte[] encrypted = cipher.doFinal(origin.getBytes(StandardCharsets.UTF_8));

            // 转为Base64
            String encryptBase64 = Base64.getEncoder().encodeToString(encrypted);

            // 转换为url传递的形式，去除base64中的特殊字符
            encryptBase64 = encryptBase64
                    .replace("+", "-")
                    .replace("/", "_")
                    .replace("=", "");

            log.info("秘钥密文: {}", encryptBase64);
            return encryptBase64;
        } catch (Exception e) {
            log.error("生成对话密钥失败", e);
            throw new RuntimeException("生成对话密钥失败", e);
        }
    }

    /**
     * 解密测试方法
     */
    public static String decryptChatSecretKey(String encryptedKey, String chatAesKey) {
        try {
            // 将URL安全的Base64转换回标准Base64
            String standardBase64 = encryptedKey
                    .replace("-", "+")
                    .replace("_", "/");

            // 添加必要的填充
            int padding = standardBase64.length() % 4;
            if (padding > 0) {
                standardBase64 += "====".substring(0, 4 - padding);
            }

            // 解码Base64
            byte[] encryptedData = Base64.getDecoder().decode(standardBase64);

            // 准备密钥
            byte[] keyBytes = chatAesKey.getBytes(StandardCharsets.UTF_8);
            // 确保密钥长度正确
            byte[] normalizedKey;
            if (keyBytes.length > 32) {
                normalizedKey = new byte[32];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, 32);
            } else if (keyBytes.length > 24) {
                normalizedKey = new byte[32];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, keyBytes.length);
            } else if (keyBytes.length > 16) {
                normalizedKey = new byte[24];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, keyBytes.length);
            } else {
                normalizedKey = new byte[16];
                System.arraycopy(keyBytes, 0, normalizedKey, 0, Math.min(keyBytes.length, 16));
            }

            // 创建密钥规范
            SecretKeySpec secretKeySpec = new SecretKeySpec(normalizedKey, "AES");

            // 创建全零IV
            byte[] ivBytes = new byte[16];
            IvParameterSpec iv = new IvParameterSpec(ivBytes);

            // 初始化解密器
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, iv);

            // 解密
            byte[] decrypted = cipher.doFinal(encryptedData);

            // 转为字符串
            String result = new String(decrypted, StandardCharsets.UTF_8);
            log.info("解密结果: {}", result);
            return result;
        } catch (Exception e) {
            log.error("解密失败", e);
            return null;
        }
    }

    public static void main(String[] args) {
        // 测试加解密
        String chatAesKey = "k3UyThNQ8KdGwVsD6AqKjrKPgCAnOdfT";
        String encrypted = generateChatSecretKey(1906648178308542465L, "64f8a565-55cd-4808-992d-00d9f1c30478", "张三", chatAesKey);
        System.out.println("加密结果: " + encrypted);

        // 测试解密
        String decrypted = decryptChatSecretKey(encrypted, chatAesKey);
        System.out.println("解密结果: " + decrypted);
    }
}
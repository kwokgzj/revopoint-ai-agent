/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JwtHelper.java
 *   @brief Jwt工具类
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-28
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-28   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.system.util.jwt;


import cn.hutool.core.lang.TypeReference;
import io.jsonwebtoken.*;
import lombok.NoArgsConstructor;
import org.springframework.util.StringUtils;

import java.lang.reflect.Array;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;

/**
 * Jwt工具类 - 使用RS256非对称加密算法
 * 适用于Spring Boot 3.x和Java 17
 *
 * @author zhangjian
 * @date 2025/04/28 10:18
 **/
@NoArgsConstructor
public class JwtHelper {

    private JwtProperties jwtProperties;

    /**
     * 公钥对象
     */
    private PublicKey publicKey;

    /**
     * 私钥对象
     */
    private PrivateKey privateKey;

    public JwtHelper(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.init();
    }

    public void setJwtProperties(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
    }

    /**
     * 初始化密钥对象
     */
    public void init() {
        try {
            // 初始化公钥
            byte[] publicKeyBytes = Base64.getDecoder().decode(jwtProperties.getPublicKey());
            X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            this.publicKey = keyFactory.generatePublic(publicKeySpec);

            // 初始化私钥
            byte[] privateKeyBytes = Base64.getDecoder().decode(jwtProperties.getPrivateKey());
            PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
            this.privateKey = keyFactory.generatePrivate(privateKeySpec);
        } catch (Exception e) {
            throw new RuntimeException("初始化RSA密钥失败", e);
        }
    }


    /**
     * 解析JWT令牌
     *
     * @param token JWT令牌字符串
     * @return JWT载荷
     * @throws RuntimeException 如果JWT验证失败
     */
    public JwtPayload parseToken(String token) throws RuntimeException {
        return parseToken(token, null);
    }

    /**
     * 解析JWT令牌，同时验证指定的受众
     *
     * @param token            JWT令牌字符串
     * @param expectedAudience 预期的受众
     * @return JWT载荷
     * @throws RuntimeException 如果JWT验证失败
     */
    public JwtPayload parseToken(String token, String expectedAudience) throws RuntimeException {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(publicKey)
                    .parseClaimsJws(token)
                    .getBody();

            // 检查是否过期
            Date expiration = claims.getExpiration();
            if (expiration != null && expiration.before(new Date())) {
                throw new RuntimeException("JWT令牌已过期");
            }

            // 验证受众
            String audience = claims.getAudience();
            if (StringUtils.hasText(expectedAudience) && !expectedAudience.equals(audience)) {
                throw new RuntimeException("JWT受众验证失败，预期：" +
                        expectedAudience + "，实际：" + audience);
            }

            JwtPayload payload = new JwtPayload();
            payload.setAud(audience);
            payload.setExp(claims.getExpiration() != null ? claims.getExpiration().getTime() / 1000 : null);
            payload.setUserId(claims.get("userId", String.class));
            payload.setJobNumber(claims.get("jobNumber", String.class));
            payload.setUserName(claims.get("userName", String.class));
            payload.setPermissions((ArrayList<String>) claims.get("permissions"));

            return payload;
        } catch (SignatureException e) {
            throw new RuntimeException("JWT签名验证失败", e);
        } catch (MalformedJwtException e) {
            throw new RuntimeException("JWT令牌格式不正确", e);
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("JWT令牌已过期", e);
        } catch (UnsupportedJwtException e) {
            throw new RuntimeException("不支持的JWT令牌", e);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("JWT声明为空", e);
        } catch (Exception e) {
            throw new RuntimeException("解析JWT令牌失败", e);
        }
    }

    /**
     * 创建JWT令牌
     *
     * @param payload JWT载荷
     * @return JWT令牌字符串
     */
    public String createToken(JwtPayload payload) {
        return createToken(payload, jwtProperties.getDefaultExpireTime());
    }

    /**
     * 创建JWT令牌，指定过期时间
     *
     * @param payload          JWT载荷
     * @param expireTimeMillis 过期时间（毫秒）
     * @return JWT令牌字符串
     */
    public String createToken(JwtPayload payload, long expireTimeMillis) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expireTimeMillis);

        // 设置过期时间（秒级时间戳）
        payload.setExp(expiryDate.getTime() / 1000);

        // 如果aud为空，使用默认受众
        if (!StringUtils.hasText(payload.getAud())) {
            payload.setAud(jwtProperties.getDefaultAudience());
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", payload.getUserId());
        claims.put("jobNumber", payload.getJobNumber());
        claims.put("userName", payload.getUserName());
        claims.put("permissions", payload.getPermissions());

        return Jwts.builder()
                .setClaims(claims)
                .setAudience(payload.getAud())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.RS256, privateKey)
                .compact();
    }

    /**
     * 验证token是否有效
     *
     * @param token JWT令牌字符串
     * @return 是否有效
     */
    public boolean validateToken(String token) {
        return validateToken(token, jwtProperties.getDefaultAudience());
    }

    /**
     * 验证token是否有效，并校验受众
     *
     * @param token            JWT令牌字符串
     * @param expectedAudience 预期的受众
     * @return 是否有效
     */
    public boolean validateToken(String token, String expectedAudience) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(publicKey)
                    .parseClaimsJws(token)
                    .getBody();

            // 验证过期时间
            Date expiration = claims.getExpiration();
            if (expiration != null && expiration.before(new Date())) {
                return false;
            }

            // 验证受众
            if (StringUtils.hasText(expectedAudience)) {
                String audience = claims.getAudience();
                return expectedAudience.equals(audience);
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 刷新token
     *
     * @param token 原JWT令牌字符串
     * @return 新的JWT令牌字符串
     * @throws RuntimeException 如果JWT验证失败
     */
    public String refreshToken(String token) throws RuntimeException {
        JwtPayload payload = parseToken(token);
        return createToken(payload);
    }

    /**
     * 生成RSA密钥对（用于开发测试）
     *
     * @return 包含Base64编码的公钥和私钥的Map
     */
    public static Map<String, String> generateKeyPair() {
        try {
            var keyGen = java.security.KeyPairGenerator.getInstance("RSA");
            keyGen.initialize(2048);
            var pair = keyGen.generateKeyPair();

            String publicKeyStr = Base64.getEncoder().encodeToString(pair.getPublic().getEncoded());
            String privateKeyStr = Base64.getEncoder().encodeToString(pair.getPrivate().getEncoded());

            Map<String, String> keyMap = new HashMap<>();
            keyMap.put("publicKey", publicKeyStr);
            keyMap.put("privateKey", privateKeyStr);

            return keyMap;
        } catch (Exception e) {
            throw new RuntimeException("生成RSA密钥对失败", e);
        }
    }
}
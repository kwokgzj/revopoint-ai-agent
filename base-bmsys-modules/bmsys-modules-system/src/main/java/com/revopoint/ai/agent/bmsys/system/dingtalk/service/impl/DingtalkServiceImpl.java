/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-03-25
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-25   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dingtalk.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiGettokenRequest;
import com.dingtalk.api.response.OapiGettokenResponse;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.redis.utils.RedisUtils;
import com.revopoint.ai.agent.bmsys.system.dingtalk.config.DingtalkProperties;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkService;
import com.taobao.api.ApiException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * @author zhangjian
 * @date 2025/03/25 14:26
 **/
@Slf4j
@Service
public class DingtalkServiceImpl implements DingtalkService {


    @Resource
    DingtalkProperties dingtalkProperties;

    private final static String DINGTALK_ACCESSTOKEN_CACHE_KEY = "dingtalk:accessToken";

    /**
     * 获取accessToken【从缓存获取】
     *
     * @return
     */
    @Override
    public String getAccessToken() {
        String cacheAccessToken = RedisUtils.getCacheObject(DINGTALK_ACCESSTOKEN_CACHE_KEY);
        if (StrUtil.isEmpty(cacheAccessToken)) {
            return refreshAndGetAccessToken();
        }
        return cacheAccessToken;
    }

    /**
     * 获取accessToken【刷新并获取】
     *
     * @return
     */
    @Override
    public String refreshAndGetAccessToken() {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/gettoken");
        OapiGettokenRequest request = new OapiGettokenRequest();
        request.setAppkey(dingtalkProperties.getAppKey());
        request.setAppsecret(dingtalkProperties.getAppSecret());
        request.setHttpMethod("GET");
        OapiGettokenResponse response = null;
        try {
            response = client.execute(request);
        } catch (ApiException e) {
            log.error("获取钉钉accessToken发生异常", e);
            throw new ServiceException("获取钉钉accessToken发生异常");
        }
        if (!response.isSuccess()) {
            log.error("获取钉钉accessToken响应码不正确, {}", response.getBody());
            throw new ServiceException("获取钉钉accessToken响应码不正确");
        }
        String accessToken = response.getAccessToken();
        Long expiresIn = response.getExpiresIn();
        log.info("获取钉钉accessToken成功, accessToken: {}, expiresIn: {}", accessToken, expiresIn);
        RedisUtils.setCacheObject(DINGTALK_ACCESSTOKEN_CACHE_KEY, accessToken, Duration.ofSeconds(expiresIn - 60));
        return accessToken;
    }

    /**
     * 获取钉钉登录授权地址
     *
     * @param redirectUrl 登录获取免登录码的地址
     * @return
     */
    @Override
    public String getDingtalkLoginUrl(String redirectUrl) {
        return String.format("https://login.dingtalk.com/oauth2/auth?" +
                        "redirect_uri=%s" +
                        "&response_type=code" +
                        "&client_id=%s" +
                        "&scope=openid" +
                        "&state=DINGTALK_LOGIN" +
                        "&prompt=consent",
                URLUtil.encodeAll(redirectUrl, StandardCharsets.UTF_8), dingtalkProperties.getAppKey());
    }

    /**
     * 获取钉钉配置
     *
     * @return
     */
    @Override
    public DingtalkProperties getDingtalkProperties() {
        return dingtalkProperties;
    }
}

/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file CloudNotifyServiceImpl.java
 *   @brief C端通知实现类
 *
 *   @author Jian Zhang
 *   @version 1.0.0
 *   @date 2024-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-06   | 1.0.0      | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.cloud.bmsys.system.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.revopoint.cloud.bmsys.common.core.config.properties.UpdateNotifyProperties;
import com.revopoint.cloud.bmsys.common.core.service.CloudNotifyService;
import com.revopoint.cloud.bmsys.common.core.vo.BmsysBaseReq;
import com.revopoint.cloud.bmsys.system.service.bo.cloud.RefreshAreaReq;
import com.revopoint.cloud.bmsys.system.service.bo.cloud.RefreshConfigReq;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * C端通知实现类
 *
 * @author Jian Zhang
 * @date 2024/08/06 11:06
 **/
@Slf4j
@Service
public class CloudNotifyServiceImpl implements CloudNotifyService {

    @Resource
    private UpdateNotifyProperties updateNotifyProperties;


    /**
     * 配置更新
     *
     * @param configKey
     */
    @Override
    @Async
    public void configUpdate(String configKey) {
        log.info("【通知C端】配置更新：{}", configKey);
        if (StrUtil.isBlank(configKey)) {
            return;
        }
        String[] notifyUrls = updateNotifyProperties.getConfigUpdateNotify().split(",");
        for (String url : notifyUrls) {
            doNotify(url, new RefreshConfigReq(configKey));
        }
    }

    /**
     * 地区更新
     *
     * @param areaCode
     */
    @Override
    @Async
    public void areaUpdate(String areaCode) {
        log.info("【通知C端】地区更新：{}", areaCode);
        if (StrUtil.isBlank(areaCode)) {
            return;
        }
        String[] notifyUrls = updateNotifyProperties.getAreaUpdateNotify().split(",");
        for (String url : notifyUrls) {
            doNotify(url, new RefreshAreaReq(areaCode));
        }
    }

    /**
     * 通知
     *
     * @param url
     * @param req
     */
    public void doNotify(String url, BmsysBaseReq req) {
        String signStr = req.computeSignStr(updateNotifyProperties.getApiSecret());
        req.setSign(signStr);
        req.setTimestamp(System.currentTimeMillis() + "");
        String jsonStr = JSONUtil.toJsonStr(req);
        log.info("【通知C端】地址：{}，请求体：{}", url, jsonStr);
        HttpResponse response = HttpUtil.createPost(url.trim())
                .header("X-SYS-FLAG", "REVOPOINT_BMSYS")
                .timeout(3000)
                .contentType("application/json;charset=UTF-8")
                .body(jsonStr)
                .execute();
        log.info("【通知C端】结果：[{}] {}", response.getStatus(), response.body());
    }
}

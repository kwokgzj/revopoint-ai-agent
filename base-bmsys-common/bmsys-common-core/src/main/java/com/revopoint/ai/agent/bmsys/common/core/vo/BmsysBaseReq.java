/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file InfraAdminBaseReq.java
 *   @brief 后台服务开发接口的请求体基类
 *
 *   @author Jian Zhang
 *   @version 1.0.0
 *   @date 2024-08-05
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-05   | 1.0.0      | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.common.core.vo;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 后台服务调用C端开放接口的请求体基类
 *
 * @author Jian Zhang
 * @date 2024/08/05 09:49
 **/
@Data
public abstract class BmsysBaseReq implements Serializable {
    @Serial
    private static final long serialVersionUID = 2015787759960147943L;
    /**
     * 毫秒级时间戳
     */
    private String timestamp;

    /**
     * 签名
     */
    private String sign;

    /**
     * 签名内请求体
     *
     * @return
     */
    abstract protected String getBodyStr();

    /**
     * 验证签名
     * @return
     */
    public boolean verifySign(String apiSecret) {
        return !StrUtil.isBlank(sign) && computeSignStr(apiSecret).equals(sign.toUpperCase());
    }

    /**
     * 计算签名
     *
     * @return
     */
    public String computeSignStr(String apiSecret) {
        return DigestUtil.md5Hex(getBodyStr() + Base64.encode(apiSecret + timestamp)).toUpperCase();
    }
}

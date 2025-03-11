/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file RefreshConfigReq.java
 *   @brief 刷新缓存的请求体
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


package com.revopoint.ai.agent.bmsys.system.service.bo.cloud;

import com.revopoint.ai.agent.bmsys.common.core.vo.BmsysBaseReq;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;

/**
 * 刷新域名缓存的请求体
 *
 * @author Jian Zhang
 * @date 2024/08/05 09:49
 **/
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class RefreshAreaReq extends BmsysBaseReq {


    public RefreshAreaReq(String areaCode) {
        this.areaCode = areaCode;
    }

    @Serial
    private static final long serialVersionUID = -3909259742692767591L;
    /**
     * 配置键
     */
    private String areaCode;


    /**
     * 签名内请求体
     *
     * @return
     */
    @Override
    protected String getBodyStr() {
        return "areaCode=" + areaCode;
    }
}

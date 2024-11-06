/**********************************************************************************
 *   Copyright (C)2014-2024 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file AreaNameServiceImpl.java
 *   @brief
 *
 *   @author Jian Zhang
 *   @version
 *   @date 2024-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2024-08-06   |       | Jian Zhang    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.cloud.bmsys.global.service.impl;

import com.revopoint.cloud.bmsys.common.core.constant.CacheNames;
import com.revopoint.cloud.bmsys.common.core.service.AreaNameService;
import com.revopoint.cloud.bmsys.common.core.utils.StringUtils;
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaVo;
import com.revopoint.cloud.bmsys.global.service.IGlobalAreaService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Jian Zhang
 * @date 2024/08/06 16:36
 **/
@Slf4j
@Service
public class AreaNameServiceImpl implements AreaNameService {

    @Resource
    IGlobalAreaService globalAreaService;

    /**
     * 通过地区码获取地区名称
     *
     * @param areaCode
     * @return
     */
    @Override
    @Cacheable(value = CacheNames.AREA_CN_LIST, key = "#areaCode")
    public String getAreaName(String areaCode) {
        if (StringUtils.isBlank(areaCode)) {
            return "/";
        }
        List<GlobalAreaVo> globalAreaVos = globalAreaService.queryCNList();
        for (GlobalAreaVo globalAreaVo : globalAreaVos) {
            if (areaCode.equals(globalAreaVo.getAreaCode())) {
                return globalAreaVo.getAreaName();
            }
        }
        return "/";
    }
}

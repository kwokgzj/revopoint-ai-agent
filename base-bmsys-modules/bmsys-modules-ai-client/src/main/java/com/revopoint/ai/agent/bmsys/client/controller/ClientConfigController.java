/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file ClientConfigController.java
 *   @brief 客户端配置接口
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-06-26
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-06-26   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.vo.ClientConfigVo;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.system.domain.SysConfig;
import com.revopoint.ai.agent.bmsys.system.mapper.SysConfigMapper;
import com.revopoint.ai.agent.bmsys.system.service.ISysConfigService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 客户端配置接口
 *
 * @author zhangjian
 * @date 2025/06/26 17:34
 **/
@Slf4j
@RestController
@RequestMapping("/api/client/configs")
public class ClientConfigController {

    @Resource
    SysConfigMapper sysConfigMapper;

    /**
     * 获取客户端配置列表
     *
     * @return 配置列表
     */
    @SaCheckLogin
    @GetMapping
    public R<List<ClientConfigVo>> getClientConfigs() {
        Collection<SysConfig> sysConfigs = sysConfigMapper.selectList(
                new LambdaQueryWrapper<SysConfig>()
                        .eq(SysConfig::getConfigType, "N")
        );
        ArrayList<ClientConfigVo> result = new ArrayList<>();

        for (SysConfig sysConfig : sysConfigs) {
            ClientConfigVo vo = new ClientConfigVo();
            vo.setConfigKey(sysConfig.getConfigKey());
            vo.setConfigName(sysConfig.getConfigName());
            vo.setConfigValue(sysConfig.getConfigValue());
            vo.setRemark(sysConfig.getRemark());
            result.add(vo);
        }
        return R.ok(result);
    }

}

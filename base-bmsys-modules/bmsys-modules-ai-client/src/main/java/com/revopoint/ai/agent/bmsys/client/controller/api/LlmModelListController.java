/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file LlmModelListController.java
 *   @brief 客户端获取大语言模型列表控制器
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-07-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-07   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.controller.api;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.bo.ModelBo;
import com.revopoint.ai.agent.bmsys.client.domain.llmmodel.vo.ModelVo;
import com.revopoint.ai.agent.bmsys.client.service.ModelService;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 客户端获取大语言模型列表控制器
 *
 * @author zhangjian
 * @date 2025/07/07 16:01
 **/
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/models")
public class LlmModelListController {


    private final ModelService modelService;

    /**
     * 获取所有模型列表
     * 对客户端提供的接口
     *
     * @param bo
     * @return
     */
    @SaCheckLogin
    @GetMapping("")
    public R<List<ModelVo>> listAll(ModelBo bo) {
        if (bo == null) {
            bo = new ModelBo();
        }
        // 查询正常状态的
        bo.setStatus("N");
        List<ModelVo> modelVoList = modelService.queryList(bo);
        // 去除status字段
        modelVoList.forEach(modelVo -> {
            modelVo.setStatus(null);
        });
        return R.ok(modelVoList);
    }
}

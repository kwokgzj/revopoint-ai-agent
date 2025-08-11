/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file PromptService.java
 *   @brief 提示词服务
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-08-06
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-08-06   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.revopoint.ai.agent.bmsys.client.domain.prompt.PromptItemVo;
import com.revopoint.ai.agent.bmsys.client.domain.prompt.PromptListResp;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTagBo;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTemplateBo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTagService;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTemplateService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;

/**
 * 提示词服务
 *
 * @author zhangjian
 * @date 2025/08/06 14:08
 **/
@Slf4j
@Service
public class PromptService {

    @Resource
    PromptTemplateService promptTemplateService;

    @Resource
    PromptTagService promptTagService;

    /**
     * 获取提示词列表
     *
     * @return
     */
    public PromptListResp getPromptList() {
        PromptListResp resp = new PromptListResp();
        // 获取所有的提示词标签列表
        PromptTagBo promptTagBo = new PromptTagBo();
        promptTagBo.setStatus("N");
        Collection<PromptTagVo> promptTagVos = promptTagService.queryList(promptTagBo);
        resp.setTags(promptTagVos);
        log.info("获取到提示词标签数量：{}", promptTagVos.size());

        PromptTemplateBo promptTemplateBo = new PromptTemplateBo();
        promptTemplateBo.setStatus("N");
        Collection<PromptTemplateVo> promptTemplateVos = promptTemplateService.queryList(promptTemplateBo);
        // 清楚详情
        for (PromptTemplateVo vo : promptTemplateVos) {
            vo.setSystemPrompt(null);
        }
        ArrayList<PromptItemVo> promptItemVos = new ArrayList<>();
        for (PromptTemplateVo vo : promptTemplateVos) {
            PromptItemVo itemVo = new PromptItemVo();
            BeanUtil.copyProperties(vo, itemVo);
            itemVo.setMcpServers(StrUtil.split(vo.getMcpServers(), ","));
            promptItemVos.add(itemVo);
        }
        promptItemVos.sort(Comparator.comparing(PromptItemVo::getSortOrder));
        resp.setPrompts(promptItemVos);
        log.info("获取到提示词数量：{}", promptTemplateVos.size());
        return resp;
    }

    /**
     * 获取提示词详情
     *
     * @param promptId 提示词 id
     * @return
     */
    public PromptTemplateVo getPromptDetail(Long promptId) {
        PromptTemplateVo vo = promptTemplateService.queryById(promptId);
        return vo;
    }
}

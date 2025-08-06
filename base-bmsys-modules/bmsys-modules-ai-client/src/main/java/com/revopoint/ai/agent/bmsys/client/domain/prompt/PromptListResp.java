/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file PromptListResp.java
 *   @brief 提示词列表响应体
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


package com.revopoint.ai.agent.bmsys.client.domain.prompt;

import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTag;
import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTemplate;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import lombok.Data;

import java.util.Collection;
import java.util.List;

/**
 * 提示词列表响应体
 *
 * @author zhangjian
 * @date 2025/08/06 14:09
 **/
@Data
public class PromptListResp {

    /**
     * 标签列表
     */
    private Collection<PromptTagVo> tags;

    /**
     * 大模型提示词列表
     */
    private Collection<PromptTemplateVo> prompts;

}

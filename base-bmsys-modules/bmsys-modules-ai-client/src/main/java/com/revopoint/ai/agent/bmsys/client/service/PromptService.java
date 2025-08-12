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
import com.revopoint.ai.agent.bmsys.agent.utils.AppPrivilegeUtils;
import com.revopoint.ai.agent.bmsys.client.domain.prompt.PromptItemVo;
import com.revopoint.ai.agent.bmsys.client.domain.prompt.PromptListResp;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTagBo;
import com.revopoint.ai.agent.bmsys.prompt.domain.bo.PromptTemplateBo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTagVo;
import com.revopoint.ai.agent.bmsys.prompt.domain.vo.PromptTemplateVo;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTagService;
import com.revopoint.ai.agent.bmsys.prompt.service.PromptTemplateService;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.service.ISysUserService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 提示词服务
 *
 * @author zhangjian
 * @date 2025/08/06 14:08
 **/
@Slf4j
@Service
@AllArgsConstructor
public class PromptService {

    @Resource
    PromptTemplateService promptTemplateService;

    @Resource
    PromptTagService promptTagService;

    @Resource
    ISysUserService sysUserService;

    @Resource
    AppPrivilegeUtils appPrivilegeUtils;

    /**
     * 获取提示词列表
     *
     * @return
     */
    public PromptListResp getPromptList(Long userId, boolean superAdmin) {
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
        // 清除详情
        for (PromptTemplateVo vo : promptTemplateVos) {
            vo.setSystemPrompt(null);
        }
        ArrayList<PromptItemVo> allPromptItemVos = new ArrayList<>();
        for (PromptTemplateVo vo : promptTemplateVos) {
            PromptItemVo itemVo = new PromptItemVo();
            BeanUtil.copyProperties(vo, itemVo);
            itemVo.setMcpServers(StrUtil.split(vo.getMcpServers(), ","));
            allPromptItemVos.add(itemVo);
        }
        allPromptItemVos.sort(Comparator.comparing(PromptItemVo::getSortOrder));
        resp.setPrompts(allPromptItemVos);
        // 2. 获取用户信息（主要是部门信息）
        SysUserVo user = sysUserService.selectUserById(userId);
        if (user == null) {
            log.info("用户信息为空，获取提示词失败");
            resp.setPrompts(Collections.emptyList());
            return resp;
        }
        // 3. 收集所有可用的提示词
        List<PromptItemVo> hasPrivApps = allPromptItemVos.stream()
                .filter(app -> checkUserAgentAccess(userId, user.getDeptId(), String.valueOf(app.getId())))
                .collect(Collectors.toList());

        resp.setPrompts(hasPrivApps);

        log.info("获取到提示词数量：{}, 用户可用提示词数量：{}", promptTemplateVos.size(), hasPrivApps.size());
        return resp;
    }

    /**
     * 检查用户是否有权限访问特定提示词
     * 复用DifyAppPrivilegeUtils中的逻辑，避免重复代码
     *
     * @param userId  用户ID
     * @param deptIds 用户部门ID列表
     * @param appCode 智能体编码
     * @return 是否有权限
     */
    private boolean checkUserAgentAccess(Long userId, String deptIds, String appCode) {
        return appPrivilegeUtils.checkUserPrivilege(userId, deptIds, appCode);
    }

    /**
     * 获取提示词详情
     *
     * @param promptId   提示词 id
     * @param userId
     * @param superAdmin
     * @return
     */
    public PromptTemplateVo getPromptDetail(Long promptId, Long userId, boolean superAdmin) {
        // 获取用户信息（主要是部门信息）
        SysUserVo user = sysUserService.selectUserById(userId);
        if (user == null) {
            throw new ServiceException("用户信息不存在");
        }

        PromptTemplateVo vo = promptTemplateService.queryById(promptId);
        if (vo == null || !"N".equals(vo.getStatus())) {
            throw new ServiceException("提示词不存在");
        }
        if (!superAdmin && !checkUserAgentAccess(userId, user.getDeptId(), String.valueOf(vo.getId()))) {
            throw new ServiceException("用户无权限访问该提示词");
        }
        return vo;
    }
}

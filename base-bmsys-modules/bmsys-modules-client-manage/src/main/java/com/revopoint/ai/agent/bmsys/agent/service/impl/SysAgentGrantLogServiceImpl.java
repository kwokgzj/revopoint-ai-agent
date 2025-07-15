/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file SysAgentGrantLogServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-05-23
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-05-23   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.agent.service.impl;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import com.revopoint.ai.agent.bmsys.agent.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.SysAgentGrantLogVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.AgentAppMapper;
import com.revopoint.ai.agent.bmsys.agent.mapper.DifyAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.SysAgentGrantLogService;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.mcp.domain.McpServer;
import com.revopoint.ai.agent.bmsys.mcp.mapper.McpServerMapper;
import com.revopoint.ai.agent.bmsys.system.domain.SysDept;
import com.revopoint.ai.agent.bmsys.system.domain.SysOperLog;
import com.revopoint.ai.agent.bmsys.system.domain.SysUser;
import com.revopoint.ai.agent.bmsys.system.domain.bo.SysOperLogBo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysOperLogVo;
import com.revopoint.ai.agent.bmsys.system.mapper.SysDeptMapper;
import com.revopoint.ai.agent.bmsys.system.mapper.SysOperLogMapper;
import com.revopoint.ai.agent.bmsys.system.mapper.SysUserMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author zhangjian
 * @date 2025/05/23 14:54
 **/
@Slf4j
@Service
@AllArgsConstructor
public class SysAgentGrantLogServiceImpl implements SysAgentGrantLogService {

    private final SysOperLogMapper baseMapper;
    private final DifyAppMapper difyAppMapper;
    private final AgentAppMapper agentAppMapper;
    private final McpServerMapper mcpServerMapper;
    private final SysUserMapper sysUserMapper;
    private final SysDeptMapper sysDeptMapper;

    /**
     * 查询智能体授权操作日志列表
     *
     * @param operLog
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<SysAgentGrantLogVo> selectPageAgentGrantLogList(SysOperLogBo operLog, PageQuery pageQuery) {
        // 查找智能体授权操作日志
        Map<String, Object> params = operLog.getParams();
        LambdaQueryWrapper<SysOperLog> lqw = new LambdaQueryWrapper<SysOperLog>()
                .eq(operLog.getStatus() != null,
                        SysOperLog::getStatus, operLog.getStatus())
                .like(StringUtils.isNotBlank(operLog.getOperName()), SysOperLog::getOperName, operLog.getOperName())
                .between(params.get("beginTime") != null && params.get("endTime") != null,
                        SysOperLog::getOperTime, params.get("beginTime"), params.get("endTime"))
                .and(q -> {
                    q.like(SysOperLog::getMethod, "updateAuthorization()")
                            .or()
                            .like(SysOperLog::getMethod, "batchAuthorization()");
                });
        if (StringUtils.isBlank(pageQuery.getOrderByColumn())) {
            pageQuery.setOrderByColumn("oper_id");
            pageQuery.setIsAsc("desc");
        }

        // 2. 查询分页数据
        Page<SysOperLogVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<SysOperLogVo> records = page.getRecords();

        // 3. 解析操作参数,收集需要查询的ID
        Set<String> agentAppCodes = new HashSet<>();
        Set<String> difyAppCodes = new HashSet<>();
        Set<Long> mcpServerIds = new HashSet<>();
        Set<Long> batchAgentIds = new HashSet<>();
        Set<Long> deptIds = new HashSet<>();
        Set<Long> userIds = new HashSet<>();

        records.forEach(logVo -> {
            if (StringUtils.isNotEmpty(logVo.getOperParam())) {
                try {
                    JSONObject paramMap = JSONUtil.toBean(logVo.getOperParam(), JSONObject.class);

                    // 根据URL判断应用类型并收集相应的ID
                    String operUrl = logVo.getOperUrl();
                    if (operUrl.contains("/system/agentapp/")) {
                        // 通用智能体
                        String appCode = paramMap.getStr("appCode");
                        if (StringUtils.isNotEmpty(appCode)) {
                            agentAppCodes.add(appCode);
                        }
                        // 批量授权时收集agentIds
                        if (paramMap.containsKey("agentIds")) {
                            List<Long> agentIds = paramMap.getBeanList("agentIds", Long.class);
                            if (agentIds != null && !agentIds.isEmpty()) {
                                batchAgentIds.addAll(agentIds);
                            }
                        }
                    } else if (operUrl.contains("/system/agent-dify/")) {
                        // Dify智能体
                        String appCode = paramMap.getStr("appCode");
                        if (StringUtils.isNotEmpty(appCode)) {
                            difyAppCodes.add(appCode);
                        }
                        // 批量授权时收集agentIds
                        if (paramMap.containsKey("agentIds")) {
                            List<Long> agentIds = paramMap.getBeanList("agentIds", Long.class);
                            if (agentIds != null && !agentIds.isEmpty()) {
                                batchAgentIds.addAll(agentIds);
                            }
                        }
                    } else if (operUrl.contains("/client/mcpserver/")) {
                        // MCP Server
                        String appCode = paramMap.getStr("appCode");
                        if (StringUtils.isNotEmpty(appCode)) {
                            try {
                                mcpServerIds.add(Long.parseLong(appCode));
                            } catch (NumberFormatException e) {
                                log.warn("无法解析MCP Server ID: {}", appCode);
                            }
                        }
                        // 批量授权时收集agentIds
                        if (paramMap.containsKey("agentIds")) {
                            List<Long> agentIds = paramMap.getBeanList("agentIds", Long.class);
                            if (agentIds != null && !agentIds.isEmpty()) {
                                mcpServerIds.addAll(agentIds);
                            }
                        }
                    }

                    // 收集部门ID
                    String deptPrivilegesStr = paramMap.getStr("departmentPrivileges");
                    if (StringUtils.isNotEmpty(deptPrivilegesStr) && !deptPrivilegesStr.equals("1")) {
                        try {
                            List<Long> deptPrivileges = Arrays.stream(deptPrivilegesStr.split(","))
                                    .filter(StringUtils::isNotEmpty)
                                    .map(Long::parseLong)
                                    .collect(Collectors.toList());
                            deptIds.addAll(deptPrivileges);
                        } catch (NumberFormatException e) {
                            log.warn("解析部门权限失败: {}", deptPrivilegesStr);
                        }
                    }

                    // 收集用户ID
                    String personalPrivilegesStr = paramMap.getStr("personalPrivileges");
                    if (StringUtils.isNotEmpty(personalPrivilegesStr)) {
                        try {
                            List<Long> userPrivileges = Arrays.stream(personalPrivilegesStr.split(","))
                                    .filter(StringUtils::isNotEmpty)
                                    .map(Long::parseLong)
                                    .collect(Collectors.toList());
                            userIds.addAll(userPrivileges);
                        } catch (NumberFormatException e) {
                            log.warn("解析个人权限失败: {}", personalPrivilegesStr);
                        }
                    }
                } catch (Exception e) {
                    log.error("解析操作参数失败", e);
                }
            }
        });

        // 4. 批量查询相关数据
        // 查询AgentApp
        final Map<String, AgentApp> agentAppMap = new HashMap<>();
        if (!agentAppCodes.isEmpty()) {
            List<AgentApp> agentApps = agentAppMapper.selectList(new LambdaQueryWrapper<AgentApp>()
                    .in(AgentApp::getAppId, agentAppCodes));
            agentAppMap
                    .putAll(agentApps.stream().collect(Collectors.toMap(AgentApp::getAppId, a -> a, (k1, k2) -> k1)));
        }

        // 查询DifyApp
        final Map<String, DifyApp> difyAppMap = new HashMap<>();
        if (!difyAppCodes.isEmpty()) {
            List<DifyApp> difyApps = difyAppMapper.selectList(new LambdaQueryWrapper<DifyApp>()
                    .in(DifyApp::getAppCode, difyAppCodes));
            difyAppMap.putAll(difyApps.stream().collect(Collectors.toMap(DifyApp::getAppCode, a -> a, (k1, k2) -> k1)));
        }

        // 查询McpServer
        final Map<Long, McpServer> mcpServerMap = new HashMap<>();
        if (!mcpServerIds.isEmpty()) {
            List<McpServer> mcpServers = mcpServerMapper.selectBatchIds(mcpServerIds);
            mcpServerMap
                    .putAll(mcpServers.stream().collect(Collectors.toMap(McpServer::getId, m -> m, (k1, k2) -> k1)));
        }

        // 查询批量授权的智能体信息
        final Map<Long, AgentApp> batchAgentAppMap = new HashMap<>();
        final Map<Long, DifyApp> batchDifyAppMap = new HashMap<>();
        if (!batchAgentIds.isEmpty()) {
            List<AgentApp> batchAgentApps = agentAppMapper.selectBatchIds(batchAgentIds);
            batchAgentAppMap
                    .putAll(batchAgentApps.stream().collect(Collectors.toMap(AgentApp::getId, a -> a, (k1, k2) -> k1)));

            List<DifyApp> batchDifyApps = difyAppMapper.selectBatchIds(batchAgentIds);
            batchDifyAppMap
                    .putAll(batchDifyApps.stream().collect(Collectors.toMap(DifyApp::getId, a -> a, (k1, k2) -> k1)));
        }

        // 查询部门信息
        final Map<Long, SysDept> deptMap = new HashMap<>();
        if (!deptIds.isEmpty()) {
            List<SysDept> depts = sysDeptMapper.selectBatchIds(deptIds);
            deptMap.putAll(depts.stream().collect(Collectors.toMap(SysDept::getDeptId, d -> d, (k1, k2) -> k1)));
        }

        // 查询用户信息
        final Map<Long, SysUser> userMap = new HashMap<>();
        if (!userIds.isEmpty()) {
            List<SysUser> users = sysUserMapper.selectBatchIds(userIds);
            userMap.putAll(users.stream().collect(Collectors.toMap(SysUser::getUserId, u -> u, (k1, k2) -> k1)));
        }

        // 5. 转换为授权日志视图对象
        List<SysAgentGrantLogVo> grantLogs = records.stream().map(logVo -> {
            SysAgentGrantLogVo grantLog = new SysAgentGrantLogVo();
            // 复制基础字段
            grantLog.setOperId(logVo.getOperId());
            grantLog.setTenantId(logVo.getTenantId());
            grantLog.setMethod(logVo.getMethod());
            grantLog.setRequestMethod(logVo.getRequestMethod());
            grantLog.setOperName(logVo.getOperName());
            grantLog.setOperUrl(logVo.getOperUrl());
            grantLog.setOperIp(logVo.getOperIp());
            grantLog.setOperLocation(logVo.getOperLocation());
            grantLog.setOperParam(logVo.getOperParam());
            grantLog.setJsonResult(logVo.getJsonResult());
            grantLog.setStatus(logVo.getStatus());
            grantLog.setErrorMsg(logVo.getErrorMsg());
            grantLog.setOperTime(logVo.getOperTime());
            grantLog.setCostTime(logVo.getCostTime());
            grantLog.setTitle(logVo.getTitle());

            // 解析操作参数并填充数据
            if (StringUtils.isNotEmpty(logVo.getOperParam())) {
                try {
                    JSONObject paramMap = JSONUtil.toBean(logVo.getOperParam(), JSONObject.class);
                    String operUrl = logVo.getOperUrl();

                    // 根据URL判断应用类型并填充智能体信息
                    if (operUrl.contains("/system/agentapp/")) {
                        // 通用智能体
                        fillAgentAppInfo(grantLog, paramMap, agentAppMap, batchAgentAppMap);
                    } else if (operUrl.contains("/system/agent-dify/")) {
                        // Dify智能体
                        fillDifyAppInfo(grantLog, paramMap, difyAppMap, batchDifyAppMap);
                    } else if (operUrl.contains("/client/mcpserver/")) {
                        // MCP Server
                        fillMcpServerInfo(grantLog, paramMap, mcpServerMap);
                    }

                    // 填充部门权限
                    fillDepartmentPrivileges(grantLog, paramMap, deptMap);

                    // 填充个人权限
                    fillPersonalPrivileges(grantLog, paramMap, userMap);
                } catch (Exception e) {
                    log.error("解析操作参数失败", e);
                }
            }
            return grantLog;
        }).collect(Collectors.toList());

        // 6. 构建返回结果
        Page<SysAgentGrantLogVo> result = new Page<>();
        result.setRecords(grantLogs);
        result.setTotal(page.getTotal());
        result.setSize(page.getSize());
        result.setCurrent(page.getCurrent());

        return TableDataInfo.build(result);
    }

    /**
     * 填充AgentApp信息
     */
    private void fillAgentAppInfo(SysAgentGrantLogVo grantLog, JSONObject paramMap,
            Map<String, AgentApp> agentAppMap, Map<Long, AgentApp> batchAgentAppMap) {
        // 单个授权
        String appCode = paramMap.getStr("appCode");
        if (StringUtils.isNotEmpty(appCode)) {
            AgentApp app = agentAppMap.get(appCode);
            if (app != null) {
                grantLog.setAgentTitle(app.getTitle());
                return;
            }
        }

        // 批量授权
        List<Long> agentIds = paramMap.getBeanList("agentIds", Long.class);
        if (agentIds != null && !agentIds.isEmpty()) {
            List<String> appNames = agentIds.stream()
                    .map(id -> Optional.ofNullable(batchAgentAppMap.get(id))
                            .map(AgentApp::getTitle)
                            .orElse(""))
                    .filter(StringUtils::isNotEmpty)
                    .collect(Collectors.toList());
            grantLog.setAgentTitle(String.join(",", appNames));
        }
    }

    /**
     * 填充DifyApp信息
     */
    private void fillDifyAppInfo(SysAgentGrantLogVo grantLog, JSONObject paramMap,
            Map<String, DifyApp> difyAppMap, Map<Long, DifyApp> batchDifyAppMap) {
        // 单个授权
        String appCode = paramMap.getStr("appCode");
        if (StringUtils.isNotEmpty(appCode)) {
            DifyApp app = difyAppMap.get(appCode);
            if (app != null) {
                grantLog.setAgentTitle(app.getTitle());
                return;
            }
        }

        // 批量授权
        List<Long> agentIds = paramMap.getBeanList("agentIds", Long.class);
        if (agentIds != null && !agentIds.isEmpty()) {
            List<String> appNames = agentIds.stream()
                    .map(id -> Optional.ofNullable(batchDifyAppMap.get(id))
                            .map(DifyApp::getTitle)
                            .orElse(""))
                    .filter(StringUtils::isNotEmpty)
                    .collect(Collectors.toList());
            grantLog.setAgentTitle(String.join(",", appNames));
        }
    }

    /**
     * 填充MCP Server信息
     */
    private void fillMcpServerInfo(SysAgentGrantLogVo grantLog, JSONObject paramMap,
            Map<Long, McpServer> mcpServerMap) {
        // 单个授权
        String appCode = paramMap.getStr("appCode");
        if (StringUtils.isNotEmpty(appCode)) {
            try {
                Long serverId = Long.parseLong(appCode);
                McpServer server = mcpServerMap.get(serverId);
                if (server != null) {
                    grantLog.setAgentTitle(server.getDisplayName());
                    return;
                }
            } catch (NumberFormatException e) {
                log.warn("无法解析MCP Server ID: {}", appCode);
            }
        }

        // 批量授权
        List<Long> agentIds = paramMap.getBeanList("agentIds", Long.class);
        if (agentIds != null && !agentIds.isEmpty()) {
            List<String> serverNames = agentIds.stream()
                    .map(id -> Optional.ofNullable(mcpServerMap.get(id))
                            .map(McpServer::getDisplayName)
                            .orElse(""))
                    .filter(StringUtils::isNotEmpty)
                    .collect(Collectors.toList());
            grantLog.setAgentTitle(String.join(",", serverNames));
        }
    }

    /**
     * 填充部门权限信息
     */
    private void fillDepartmentPrivileges(SysAgentGrantLogVo grantLog, JSONObject paramMap,
            Map<Long, SysDept> deptMap) {
        String deptPrivilegesStr = paramMap.getStr("departmentPrivileges");
        if (StringUtils.isNotEmpty(deptPrivilegesStr) && !deptPrivilegesStr.equals("1")) {
            try {
                List<Long> deptPrivileges = Arrays.stream(deptPrivilegesStr.split(","))
                        .filter(StringUtils::isNotEmpty)
                        .map(Long::parseLong)
                        .collect(Collectors.toList());
                if (!deptPrivileges.isEmpty()) {
                    List<String> deptNames = deptPrivileges.stream()
                            .map(id -> Optional.ofNullable(deptMap.get(id))
                                    .map(SysDept::getDeptName)
                                    .orElse(""))
                            .filter(StringUtils::isNotEmpty)
                            .collect(Collectors.toList());
                    grantLog.setDepartmentPrivilege(String.join(",", deptNames));
                }
            } catch (NumberFormatException e) {
                log.warn("解析部门权限失败: {}", deptPrivilegesStr);
            }
        }
    }

    /**
     * 填充个人权限信息
     */
    private void fillPersonalPrivileges(SysAgentGrantLogVo grantLog, JSONObject paramMap,
            Map<Long, SysUser> userMap) {
        String personalPrivilegesStr = paramMap.getStr("personalPrivileges");
        if (StringUtils.isNotEmpty(personalPrivilegesStr)) {
            try {
                List<Long> userPrivileges = Arrays.stream(personalPrivilegesStr.split(","))
                        .filter(StringUtils::isNotEmpty)
                        .map(Long::parseLong)
                        .collect(Collectors.toList());
                if (!userPrivileges.isEmpty()) {
                    List<String> userNames = userPrivileges.stream()
                            .map(id -> Optional.ofNullable(userMap.get(id))
                                    .map(SysUser::getNickName)
                                    .orElse(""))
                            .filter(StringUtils::isNotEmpty)
                            .collect(Collectors.toList());
                    grantLog.setPersonPrivilege(String.join(",", userNames));
                }
            } catch (NumberFormatException e) {
                log.warn("解析个人权限失败: {}", personalPrivilegesStr);
            }
        }
    }
}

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
import com.revopoint.ai.agent.bmsys.agent.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.SysAgentGrantLogVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.DifyAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.SysAgentGrantLogService;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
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
                    q.eq(SysOperLog::getTitle, "智能体授权")
                            .or()
                            .eq(SysOperLog::getTitle, "智能体批量授权");
                });
        if (StringUtils.isBlank(pageQuery.getOrderByColumn())) {
            pageQuery.setOrderByColumn("oper_id");
            pageQuery.setIsAsc("desc");
        }


        // 2. 查询分页数据
        Page<SysOperLogVo> page = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<SysOperLogVo> records = page.getRecords();

        // 填充智能体的名称、部门名称、个人名称
        // 先查出所有的，然后使用代码进行匹配填充。
// 3. 解析操作参数,收集需要查询的ID
        Set<Long> appIds = new HashSet<>();
        Set<Long> deptIds = new HashSet<>();
        Set<Long> userIds = new HashSet<>();

        records.forEach(logVo -> {
            if (StringUtils.isNotEmpty(logVo.getOperParam())) {
                try {
                    JSONObject paramMap = JSONUtil.toBean(logVo.getOperParam(), JSONObject.class);

                    // 收集appId
                    Long appId = paramMap.getLong("id");
                    if (appId != null) {
                        appIds.add(appId);
                    }

                    // 收集agentIds
                    List<Long> agentIdsObj = paramMap.getBeanList("agentIds", Long.class);
                    if (agentIdsObj != null && !agentIdsObj.isEmpty()) {
                        appIds.addAll(agentIdsObj);
                    }

                    // 收集部门ID
                    List<Long> deptPrivileges = paramMap.getBeanList("departmentPrivileges", Long.class);
                    if (deptPrivileges != null && !deptPrivileges.isEmpty()) {
                        deptIds.addAll(deptPrivileges);
                    }

                    // 收集用户ID
                    List<Long> userPrivileges = paramMap.getBeanList("personalPrivileges", Long.class);
                    if (userPrivileges != null && !userPrivileges.isEmpty()) {
                        userIds.addAll(userPrivileges);
                    }
                } catch (Exception e) {
                    log.error("解析操作参数失败", e);
                }
            }
        });

        // 4. 批量查询相关数据
        final Map<Long, DifyApp> appMap = new HashMap<>();
        if (!appIds.isEmpty()) {
            List<DifyApp> apps = difyAppMapper.selectList(new LambdaQueryWrapper<DifyApp>()
                    .in(DifyApp::getId, appIds));
            appMap.putAll(apps.stream().collect(Collectors.toMap(DifyApp::getId, a -> a, (k1, k2) -> k1)));
        }

        final Map<Long, SysDept> deptMap = new HashMap<>();
        if (!deptIds.isEmpty()) {
            List<SysDept> depts = sysDeptMapper.selectBatchIds(deptIds);
            deptMap.putAll(depts.stream().collect(Collectors.toMap(SysDept::getDeptId, d -> d, (k1, k2) -> k1)));
        }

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

                    // 填充智能体信息
                    Long appId = paramMap.getLong("id");
                    if (appId != null) {
                        DifyApp app = appMap.get(appId);
                        if (app != null) {
                            grantLog.setAgentTitle(app.getTitle());
                        }
                    }
                    // 填充批量智能体信息
                    List<Long> agentIdsObj = paramMap.getBeanList("agentIds", Long.class);

                    if (agentIdsObj != null && !agentIdsObj.isEmpty()) {
                        // 使用逗号拼接多个
                        List<String> appNames = agentIdsObj.stream()
                                .map(id -> Optional.ofNullable(appMap.get(id))
                                        .map(DifyApp::getTitle)
                                        .orElse(""))
                                .filter(StringUtils::isNotEmpty)
                                .collect(Collectors.toList());
                        grantLog.setAgentTitle(String.join(",", appNames));
                    }


                    // 填充部门权限
                    List<Long> deptPrivileges = paramMap.getBeanList("departmentPrivileges", Long.class);
                    if (deptPrivileges != null && !deptPrivileges.isEmpty()) {
                        List<String> deptNames = deptPrivileges.stream()
                                .map(id -> Optional.ofNullable(deptMap.get(id))
                                        .map(SysDept::getDeptName)
                                        .orElse(""))
                                .filter(StringUtils::isNotEmpty)
                                .collect(Collectors.toList());
                        grantLog.setDepartmentPrivilege(String.join(",", deptNames));
                    }

                    // 填充个人权限
                    List<Long> userPrivileges = paramMap.getBeanList("personalPrivileges", Long.class);
                    if (userPrivileges != null && !userPrivileges.isEmpty()) {
                        List<String> userNames = userPrivileges.stream()
                                .map(id -> Optional.ofNullable(userMap.get(id))
                                        .map(SysUser::getNickName)
                                        .orElse(""))
                                .filter(StringUtils::isNotEmpty)
                                .collect(Collectors.toList());
                        grantLog.setPersonPrivilege(String.join(",", userNames));
                    }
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
}

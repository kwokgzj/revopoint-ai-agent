/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkDeptServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-03-25
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-25   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dingtalk.service.impl;

import cn.hutool.core.util.NumberUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiV2DepartmentGetRequest;
import com.dingtalk.api.request.OapiV2DepartmentListsubRequest;
import com.dingtalk.api.response.OapiV2DepartmentGetResponse;
import com.dingtalk.api.response.OapiV2DepartmentListsubResponse;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkDeptService;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkService;
import com.revopoint.ai.agent.bmsys.system.domain.SysDept;
import com.revopoint.ai.agent.bmsys.system.mapper.SysDeptMapper;
import com.revopoint.ai.agent.bmsys.system.service.ISysConfigService;
import com.taobao.api.ApiException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author zhangjian
 * @date 2025/03/25 14:14
 **/
@Slf4j
@Service
public class DingtalkDeptServiceImpl implements DingtalkDeptService {

    @Resource
    DingtalkService dingtalkService;

    @Resource
    SysDeptMapper sysDeptMapper;

    @Resource
    ISysConfigService sysConfigService;


    /**
     * 获取钉钉上所有的部门信息
     *
     * @return 部门信息列表
     * @throws Exception
     */
    @Override
    public List<SysDept> getAllDepartmentList() {
        String deptRootId = sysConfigService.selectConfigByKey("sys.dept.rootId");
        Long rootId = NumberUtil.parseLong(deptRootId, 1L);
        log.info("获取钉钉上所有的部门信息:根部门ID={}", rootId);
        // 根节点部门ID
        return getAllDepartmentList(rootId);
    }

    /**
     * 获取某个部门下的所有部门信息
     *
     * @param deptId
     * @return
     * @throws Exception
     */
    @Override
    public List<SysDept> getAllDepartmentList(Long deptId) {
        // 查找这个部门的基本信息
        SysDept rootDept = sysDeptMapper.selectOne(
                new LambdaQueryWrapper<SysDept>()
                        .eq(SysDept::getDeptId, deptId)
        );

        if (rootDept == null) {
            // 因为后续需要查询这个部门的祖级列表，所以这里抛出异常
            log.warn("获取某个部门下的所有部门信息:此部门不存在数据库中");
            throw new ServiceException("此部门不存在");
        }
        // 创建结果列表，用于存储所有部门
        List<SysDept> allDepartments = new ArrayList<>();

        // 更新root部门的信息
        OapiV2DepartmentGetResponse.DeptGetResponse rootDeptDetail = queryDepartmentDetail(deptId);
        if (Objects.nonNull(rootDeptDetail)) {
            rootDept.setDeptName(rootDeptDetail.getName());
        }

        // 添加根部门到结果列表
        allDepartments.add(rootDept);

        // 递归获取所有部门
        getAllDepartmentsRecursively(rootDept.getDeptId(), rootDept.getAncestors(), allDepartments);

        // 打印所有部门信息
        log.info("获取到的所有部门数量: {}", allDepartments.size());
        return allDepartments;
    }


    /**
     * 将钉钉API返回的部门信息转换为SysDept对象
     *
     * @param deptResponse    钉钉API返回的部门信息
     * @param parentAncestors 父部门的祖级列表
     * @param orderNum        显示顺序
     * @return SysDept对象
     */
    private SysDept convertToSysDept(OapiV2DepartmentListsubResponse.DeptBaseResponse deptResponse, String parentAncestors, int orderNum) {
        SysDept sysDept = new SysDept();
        sysDept.setDeptId(deptResponse.getDeptId());
        sysDept.setParentId(deptResponse.getParentId());
        sysDept.setDeptName(deptResponse.getName());

        // 设置祖级列表（父部门的祖级列表 + 父部门ID）
        sysDept.setAncestors(parentAncestors + "," + deptResponse.getParentId());

        // 设置其他属性
        sysDept.setOrderNum(orderNum);
        sysDept.setStatus("0");  // 状态：正常
        sysDept.setDelFlag("0"); // 未删除

        return sysDept;
    }


    /**
     * 递归获取所有部门
     *
     * @param parentId        父部门ID
     * @param parentAncestors 父部门的祖级列表
     * @param allDepartments  用于存储所有部门的列表
     * @throws ApiException API异常
     */
    private void getAllDepartmentsRecursively(Long parentId, String parentAncestors, List<SysDept> allDepartments) {
        // 获取指定部门的子部门
        List<OapiV2DepartmentListsubResponse.DeptBaseResponse> childDepts = getDepartmentListsub(parentId);

        // 如果没有子部门，直接返回
        if (childDepts == null || childDepts.isEmpty()) {
            return;
        }

        // 遍历每个子部门
        int orderNum = 1;
        for (OapiV2DepartmentListsubResponse.DeptBaseResponse deptResponse : childDepts) {
            // 转换为SysDept对象
            SysDept sysDept = convertToSysDept(deptResponse, parentAncestors, orderNum++);

            // 添加到结果列表
            allDepartments.add(sysDept);

            // 递归获取该部门的子部门
            getAllDepartmentsRecursively(sysDept.getDeptId(), sysDept.getAncestors(), allDepartments);
        }
    }


    /**
     * 获取部门列表【调用钉钉接口获取】
     *
     * @param deptId 部门ID
     * @return 部门列表
     * @throws ApiException API异常
     */
    private List<OapiV2DepartmentListsubResponse.DeptBaseResponse> getDepartmentListsub(Long deptId) {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/department/listsub");
        OapiV2DepartmentListsubRequest req = new OapiV2DepartmentListsubRequest();
        req.setDeptId(deptId);
        req.setLanguage("zh_CN");
        OapiV2DepartmentListsubResponse rsp = null;
        log.debug("请求部门ID: {}", deptId);
        try {
            rsp = client.execute(req, dingtalkService.getAccessToken());
        } catch (ApiException e) {
            log.error("获取部门列表发生异常", e);
            throw new ServiceException("获取部门列表发生异常");
        }

        log.debug("API返回结果: {}", rsp.getBody());

        if (!rsp.isSuccess()) {
            log.error("获取部门列表失败: {}", rsp.getBody());
            throw new ServiceException("获取部门列表失败");
        }
        return rsp.getResult();
    }

    /**
     * 获取部门详情【从钉钉获取】
     *
     * @param deptId 部门ID
     * @return
     */
    private OapiV2DepartmentGetResponse.DeptGetResponse queryDepartmentDetail(Long deptId) {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/department/get");
        OapiV2DepartmentGetRequest req = new OapiV2DepartmentGetRequest();
        req.setDeptId(deptId);
        req.setLanguage("zh_CN");
        OapiV2DepartmentGetResponse rsp = null;
        try {
            rsp = client.execute(req, dingtalkService.getAccessToken());
        } catch (ApiException e) {
            log.error("获取部门详情发生异常", e);
            throw new ServiceException("获取部门详情发生异常");
        }
        if (!rsp.isSuccess()) {
            log.error("获取部门详情失败: {}", rsp.getBody());
            throw new ServiceException("获取部门详情失败");
        }
        return rsp.getResult();
    }
}

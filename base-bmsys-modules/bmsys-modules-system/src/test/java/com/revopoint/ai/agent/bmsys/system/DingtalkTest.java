/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkTest.java
 *   @brief 钉钉SDK测试
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-25
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-25   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system;

import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiGettokenRequest;
import com.dingtalk.api.request.OapiUserListsimpleRequest;
import com.dingtalk.api.request.OapiV2DepartmentListsubRequest;
import com.dingtalk.api.request.OapiV2UserListRequest;
import com.dingtalk.api.response.OapiGettokenResponse;
import com.dingtalk.api.response.OapiUserListsimpleResponse;
import com.dingtalk.api.response.OapiV2DepartmentListsubResponse;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.revopoint.ai.agent.bmsys.system.domain.SysDept;
import com.taobao.api.ApiException;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * 钉钉SDK测试
 *
 * @author zhangjian
 * @date 2025/03/25 11:31
 **/
public class DingtalkTest {

    private static final String APP_KEY = "dingibplvuvff3cmxszt";
    private static final String APP_SECRET = "kUPiI6rsZJcABRie4DB6hgZ290olFouectRP0lXJuUJZs-wU1K46H-MKJODEPNnV";


    private static String accessToken = "3e190a47f7b13380ad6507a7a2c7edc0";


    /**
     * 获取企业下所有部门列表
     * 1. 调用服务端API-获取部门列表接口，入参部门字段传1，获取企业通讯录根部门下的一级子部门信息。
     * 2. 根据部门ID信息，获取的结果中有部门的父部门ID和本部门ID，循环获取每一个部门下的部门列表，直到每一个部门ID作为参数时获取的结果为空，就可以获取到企业所有的部门信息。（部门层级不确定）
     * @throws ApiException
     */
    @Test
    public void testGetAllDepartmentList() throws ApiException {
        // 创建结果列表，用于存储所有部门
        List<SysDept> allDepartments = new ArrayList<>();

        // 获取根部门
        SysDept rootDept = new SysDept();
        rootDept.setDeptId(1L);  // 根部门ID
        rootDept.setParentId(0L);        // 根部门的父ID设为0
        rootDept.setDeptName("知象光电");    // 设置根部门名称
        rootDept.setAncestors("0");      // 根部门的祖级列表
        rootDept.setOrderNum(1);         // 显示顺序
        rootDept.setStatus("0");         // 状态：正常
        rootDept.setDelFlag("0");        // 未删除

        // 添加根部门到结果列表
        allDepartments.add(rootDept);

        // 递归获取所有部门
        getAllDepartmentsRecursively(rootDept.getDeptId(), rootDept.getAncestors(), allDepartments);

        // 打印所有部门信息
        System.out.println("获取到的所有部门数量: " + allDepartments.size());
        for (SysDept dept : allDepartments) {
            System.out.println("部门ID: " + dept.getDeptId() +
                    ", 部门名称: " + dept.getDeptName() +
                    ", 父部门ID: " + dept.getParentId() +
                    ", 祖级列表: " + dept.getAncestors());
        }

        System.out.println("获取到的所有部门数量: " + allDepartments.size());
    }

    /**
     * 递归获取所有部门
     *
     * @param parentId 父部门ID
     * @param parentAncestors 父部门的祖级列表
     * @param allDepartments 用于存储所有部门的列表
     * @throws ApiException API异常
     */
    private void getAllDepartmentsRecursively(Long parentId, String parentAncestors, List<SysDept> allDepartments) throws ApiException {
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
     * 将钉钉API返回的部门信息转换为SysDept对象
     *
     * @param deptResponse 钉钉API返回的部门信息
     * @param parentAncestors 父部门的祖级列表
     * @param orderNum 显示顺序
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
     * 获取部门列表
     *
     * @param deptId 部门ID
     * @return 部门列表
     * @throws ApiException API异常
     */
    public List<OapiV2DepartmentListsubResponse.DeptBaseResponse> getDepartmentListsub(Long deptId) throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/department/listsub");
        OapiV2DepartmentListsubRequest req = new OapiV2DepartmentListsubRequest();
        req.setDeptId(deptId);
        req.setLanguage("zh_CN");
        OapiV2DepartmentListsubResponse rsp = client.execute(req, accessToken);

        // 打印API返回的JSON结果，用于调试
        System.out.println("请求部门ID: " + deptId);
        System.out.println("API返回结果: " + rsp.getBody());

        if (rsp.isSuccess()) {
            return rsp.getResult();
        } else {
            System.err.println("获取部门列表失败: " + rsp.getErrmsg());
            return new ArrayList<>();
        }
    }
    /**
     * 获取企业内部应用的access_token
     * https://open.dingtalk.com/document/orgapp/obtain-orgapp-token?spm=ding_open_doc.document.0.0.7f1b5242I9K1rk
     * @throws ApiException
     */
    @Test
    public void testGetAccessToken() throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/gettoken");
        OapiGettokenRequest request = new OapiGettokenRequest();
        request.setAppkey(APP_KEY);
        request.setAppsecret(APP_SECRET);
        request.setHttpMethod("GET");
        OapiGettokenResponse response = client.execute(request);
        // 0b4477b5c871331a877dfec812ad1e6b
        System.out.println(response.getBody());
    }


    /**
     * 获取部门用户基础信息
     * https://open.dingtalk.com/document/orgapp/queries-the-simple-information-of-a-department-user
     */
    @Test
    public void testGetUserBriefListInDept() throws ApiException {
        Long deptId = 1L;
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/user/listsimple");
        OapiUserListsimpleRequest req = new OapiUserListsimpleRequest();
        req.setDeptId(deptId);
        req.setCursor(0L);
        req.setSize(100L);
        req.setOrderField("modify_desc");
        req.setContainAccessLimit(false);
        req.setLanguage("zh_CN");
        OapiUserListsimpleResponse rsp = client.execute(req, accessToken);
        System.out.println(rsp.getBody());
    }


    /**
     * 获取部门用户详情
     * https://open.dingtalk.com/document/orgapp/queries-the-complete-information-of-a-department-user?spm=ding_open_doc.document.0.0.3f42777dxtn9W6
     */
    @Test
    public void testGetUserDetailListInDept() throws ApiException {
        Long deptId = 924530871L;
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/list");
        OapiV2UserListRequest req = new OapiV2UserListRequest();
        req.setDeptId(deptId);
        req.setCursor(0L);
        req.setSize(2L);
        req.setOrderField("modify_desc");
        req.setContainAccessLimit(false);
        req.setLanguage("zh_CN");
        OapiV2UserListResponse rsp = client.execute(req, accessToken);
        System.out.println(rsp.getBody());
    }

}

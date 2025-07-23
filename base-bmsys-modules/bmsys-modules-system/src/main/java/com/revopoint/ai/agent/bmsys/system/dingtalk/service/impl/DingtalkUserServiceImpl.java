/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkUserServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-03-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-27   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.dingtalk.service.impl;

import cn.hutool.core.util.StrUtil;
import com.aliyun.dingtalkcontact_1_0.models.GetUserHeaders;
import com.aliyun.dingtalkcontact_1_0.models.GetUserResponse;
import com.aliyun.dingtalkcontact_1_0.models.GetUserResponseBody;
import com.aliyun.dingtalkoauth2_1_0.models.GetUserTokenRequest;
import com.aliyun.dingtalkoauth2_1_0.models.GetUserTokenResponse;
import com.aliyun.dingtalkoauth2_1_0.models.GetUserTokenResponseBody;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiV2UserListRequest;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkService;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkUserService;
import com.revopoint.ai.agent.bmsys.system.mapper.SysDeptMapper;
import com.taobao.api.ApiException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zhangjian
 * @date 2025/03/27 13:36
 **/
@Slf4j
@Service
public class DingtalkUserServiceImpl implements DingtalkUserService {

    @Resource
    private SysDeptMapper sysDeptMapper;

    @Resource
    private DingtalkService dingtalkService;


    /**
     * 获取某个部门下的用户（不会递归查询）
     *
     * @param deptId 部门ID
     * @return
     */
    @Override
    public List<OapiV2UserListResponse.ListUserResponse> getUserInDept(Long deptId) {
        return fetchDingtalkUserByDept(deptId);
    }

    /**
     * 获取某个部门与其所有子部门的用户（递归查询）
     * 该方法递归获取指定部门及其所有子部门的用户，并通过unionId进行去重
     *
     * @param deptId 部门ID
     * @return 去重后的用户列表
     */
    @Override
    public List<OapiV2UserListResponse.ListUserResponse> getAllUserInDept(Long deptId) {
        log.info("开始获取部门及其所有子部门的用户, deptId: {}", deptId);

        // 查找到所有子部门
        List<Long> allChildrenDeptId = sysDeptMapper.getAllChildrenDeptId(deptId);
        log.info("部门ID: {}, 所有子部门ID: {}", deptId, allChildrenDeptId);

        // 使用Map进行去重，key为unionId，value为用户对象
        Map<String, OapiV2UserListResponse.ListUserResponse> uniqueUserMap = new HashMap<>();

        int totalDepts = allChildrenDeptId.size();
        int processedDepts = 0;

        for (Long childDeptId : allChildrenDeptId) {
            processedDepts++;
            log.info("正在获取部门deptId= {} 用户, {} / {}", childDeptId, processedDepts, totalDepts);

            List<OapiV2UserListResponse.ListUserResponse> deptUsers = fetchDingtalkUserByDept(childDeptId);

            // 将获取到的用户按unionId放入Map中实现去重
            for (OapiV2UserListResponse.ListUserResponse user : deptUsers) {
                String unionId = user.getUnionid();
                if (StrUtil.isNotBlank(unionId)) {
                    uniqueUserMap.put(unionId, user);
                } else {
                    log.warn("用户[{}]没有unionId，无法进行去重，将保留该用户", user.getName());
                    // 对于没有unionId的用户，使用userId作为备选key
                    String userId = user.getUserid();
                    if (StrUtil.isNotBlank(userId)) {
                        uniqueUserMap.put("userid:" + userId, user);
                    }
                }
            }

            log.info("部门deptId={}  用户, {} / {} 获取完成", childDeptId, processedDepts, totalDepts);
        }

        // 将Map中的值转换为List
        List<OapiV2UserListResponse.ListUserResponse> result = new ArrayList<>(uniqueUserMap.values());

        log.info("获取部门（{}）及其所有子部门的用户完成, 原始用户数量: {}, 去重后用户数量: {}",
                deptId, uniqueUserMap.size(), result.size());

        return result;
    }

    /**
     * 通过免登码获取用户信息
     *
     * @param authCode
     * @return
     */
    @Override
    public GetUserResponseBody getUserByAuthCode(String authCode) {
        Config config = new Config();
        config.protocol = "https";
        config.regionId = "central";

        GetUserTokenResponse userTokenRsp = null;
        try {
            com.aliyun.dingtalkoauth2_1_0.Client client = new com.aliyun.dingtalkoauth2_1_0.Client(config);
            GetUserTokenRequest getUserTokenRequest = new GetUserTokenRequest()
                    .setClientId(dingtalkService.getDingtalkProperties().getAppKey())
                    .setClientSecret(dingtalkService.getDingtalkProperties().getAppSecret())
                    .setCode(authCode)
                    .setGrantType("authorization_code");
            log.info("开始获取钉钉用户User Token, authCode: {}", authCode);
            userTokenRsp = client.getUserToken(getUserTokenRequest);
        } catch (TeaException err) {
            if (!com.aliyun.teautil.Common.empty(err.code) && !com.aliyun.teautil.Common.empty(err.message)) {
                log.error("获取钉钉用户User Token发生异常, 错误码: {}, 错误信息: {}", err.code, err.message);
                throw new ServiceException("获取钉钉用户User Token发生异常: " + err.message);
            }
        } catch (Exception e) {
            log.error("获取钉钉用户User Token发生异常", e);
            throw new ServiceException("获取钉钉用户User Token发生异常");
        }
        if (userTokenRsp == null || userTokenRsp.getStatusCode() != 200) {
            log.error("获取钉钉用户User Token失败, 错误信息: {}", userTokenRsp == null ? "" : userTokenRsp.getBody());
            throw new ServiceException("获取钉钉用户User Token失败: " + (userTokenRsp == null ? "未知错误" : userTokenRsp.getBody()));
        }
        GetUserTokenResponseBody userToken = userTokenRsp.getBody();
        log.info("获取钉钉用户User Token成功, {}", userToken);

        // 下面开始获取用户信息
        GetUserHeaders getUserHeaders = new GetUserHeaders();
        getUserHeaders.xAcsDingtalkAccessToken = userToken.getAccessToken();
        GetUserResponse userInfoRsp = null;
        try {
            com.aliyun.dingtalkcontact_1_0.Client userInfoClient = new com.aliyun.dingtalkcontact_1_0.Client(config);
            userInfoRsp = userInfoClient.getUserWithOptions("me", getUserHeaders, new RuntimeOptions());
        } catch (TeaException err) {
            if (!com.aliyun.teautil.Common.empty(err.code) && !com.aliyun.teautil.Common.empty(err.message)) {
                log.error("获取钉钉用户信息发生异常, 错误码: {}, 错误信息: {}", err.code, err.message);
                throw new ServiceException("获取钉钉用户信息发生异常");
            }
        } catch (Exception _err) {
            TeaException err = new TeaException(_err.getMessage(), _err);
            if (!com.aliyun.teautil.Common.empty(err.code) && !com.aliyun.teautil.Common.empty(err.message)) {
                log.error("获取钉钉用户信息发生异常, 错误码: {}, 错误信息: {}", err.code, err.message);
                throw new ServiceException("获取钉钉用户信息发生异常");
            }
        }

        GetUserResponseBody userInfoRspBody = userInfoRsp.getBody();
        if (userInfoRsp == null || userInfoRsp.getStatusCode() != 200) {
            log.error("获取钉钉用户信息失败, 错误信息: {}", userInfoRsp == null ? "" : userInfoRspBody);
            throw new ServiceException("获取钉钉用户User Token失败");
        }
        log.info("获取钉钉用户信息成功, {}", userInfoRspBody);

        return userInfoRspBody;
    }

    /**
     * 从钉钉服务器获取某个部门下的用户
     */
    private List<OapiV2UserListResponse.ListUserResponse> fetchDingtalkUserByDept(Long deptId) {
        ArrayList<OapiV2UserListResponse.ListUserResponse> allResult = new ArrayList<>();
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/list");
        OapiV2UserListRequest req = new OapiV2UserListRequest();
        req.setDeptId(deptId);
        req.setSize(100L);
        req.setOrderField("modify_desc");
        req.setContainAccessLimit(false);
        req.setLanguage("zh_CN");
        OapiV2UserListResponse rsp = null;
        Long nextCursor = 0L;
        do {
            req.setCursor(nextCursor);

            try {
                log.info("开始获取钉钉用户, deptId: {}, nextCursor: {}", deptId, nextCursor);
                rsp = client.execute(req, dingtalkService.getAccessToken());

                if (!rsp.isSuccess()) {
                    log.error("获取钉钉用户失败, 错误信息: {}", rsp.getBody());
                    nextCursor = null;
                    continue;
                }

                OapiV2UserListResponse.PageResult result = rsp.getResult();

                if (rsp.getResult().getHasMore()) {
                    nextCursor = rsp.getResult().getNextCursor();
                } else {
                    nextCursor = null;
                }

                if (result != null && result.getList() != null) {
                    allResult.addAll(result.getList());
                    log.info("获取钉钉用户成功, deptId: {}, nextCursor: {}, 本次获取用户数量：{}", deptId, nextCursor, result.getList().size());
                }

            } catch (ApiException e) {
                log.error("获取钉钉用户发生异常", e);
                return new ArrayList<>();
            }
        } while (nextCursor != null);

        return allResult;

    }
}

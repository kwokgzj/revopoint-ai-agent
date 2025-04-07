/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file DingtalkAuthStrategy.java
 *   @brief 钉钉认证策略
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-04-02
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-02   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.aliyun.dingtalkcontact_1_0.models.GetUserResponseBody;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dingtalk.api.response.OapiSnsGetuserinfoBycodeResponse;
import com.dingtalk.api.response.OapiV2UserGetuserinfoResponse;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginBody;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.core.enums.LoginType;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.dingtalk.domain.DingtalkUser;
import com.revopoint.ai.agent.bmsys.system.dingtalk.mapper.DingtalkUserMapper;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkService;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkUserService;
import com.revopoint.ai.agent.bmsys.system.domain.vo.LoginVo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysClientVo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.mapper.SysUserMapper;
import com.revopoint.ai.agent.bmsys.system.service.IAuthStrategy;
import com.revopoint.ai.agent.bmsys.system.service.SysLoginService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 钉钉认证策略
 *
 * @author zhangjian
 * @date 2025/04/02 16:45
 **/
@Slf4j
@Service("dingtalk" + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class DingtalkAuthStrategy implements IAuthStrategy {

    private final DingtalkUserService dingtalkUserService;

    private final SysLoginService loginService;
    private final SysUserMapper userMapper;
    private final DingtalkUserMapper dingtalkUserMapper;


    /**
     * 登录
     *
     * @param body   登录对象
     * @param client 授权管理视图对象
     * @return 登录验证信息
     */
    @Override

    public LoginVo login(String body, SysClientVo client) {
        LoginBody loginBody = JSONUtil.toBean(body, LoginBody.class);
        if (loginBody == null || StrUtil.hasBlank(loginBody.getCode(), loginBody.getTenantId())) {
            throw new ServiceException("登录信息不完整");
        }
        GetUserResponseBody userByAuthCode = dingtalkUserService.getUserByAuthCode(loginBody.getCode());
        log.info("userByAuthCode:{}", userByAuthCode);


        DingtalkUser dingtalkUser = dingtalkUserMapper.selectOne(new LambdaQueryWrapper<DingtalkUser>()
                .eq(DingtalkUser::getUnionId, userByAuthCode.getUnionId())
                .eq(DingtalkUser::getStatus, "N")
        );
        if (dingtalkUser == null) {
            throw new ServiceException("用户不存在或被禁用，请联系管理员！");
        }
        SysUserVo user = userMapper.selectVoById(dingtalkUser.getSysUserId());
        // 此处可根据登录用户的数据不同 自行创建 loginUser
        LoginUser loginUser = loginService.buildLoginUser(user);
        loginUser.setClientKey(client.getClientKey());
        loginUser.setDeviceType(client.getDeviceType());
        SaLoginModel model = new SaLoginModel();
        model.setDevice(client.getDeviceType());
        // 自定义分配 不同用户体系 不同 token 授权时间 不设置默认走全局 yml 配置
        // 例如: 后台用户30分钟过期 app用户1天过期
        model.setTimeout(client.getTimeout());
        model.setActiveTimeout(client.getActiveTimeout());
        model.setExtra(LoginHelper.CLIENT_KEY, client.getClientId());
        // 生成token
        LoginHelper.login(loginUser, model);

        LoginVo loginVo = new LoginVo();
        loginVo.setAccessToken(StpUtil.getTokenValue());
        loginVo.setExpireIn(StpUtil.getTokenTimeout());
        loginVo.setClientId(client.getClientId());
        return loginVo;
    }
}

package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.revopoint.ai.agent.bmsys.common.core.constant.Constants;
import com.revopoint.ai.agent.bmsys.common.core.constant.GlobalConstants;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.PasswordLoginBody;
import com.revopoint.ai.agent.bmsys.common.core.enums.LoginType;
import com.revopoint.ai.agent.bmsys.common.core.enums.UserStatus;
import com.revopoint.ai.agent.bmsys.common.core.exception.user.CaptchaException;
import com.revopoint.ai.agent.bmsys.common.core.exception.user.CaptchaExpireException;
import com.revopoint.ai.agent.bmsys.common.core.exception.user.UserException;
import com.revopoint.ai.agent.bmsys.common.core.utils.MessageUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.ValidatorUtils;
import com.revopoint.ai.agent.bmsys.common.redis.utils.RedisUtils;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.common.web.config.properties.CaptchaProperties;
import com.revopoint.ai.agent.bmsys.system.domain.SysUser;
import com.revopoint.ai.agent.bmsys.system.domain.vo.LoginVo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysClientVo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.mapper.SysUserMapper;
import com.revopoint.ai.agent.bmsys.system.service.IAuthStrategy;
import com.revopoint.ai.agent.bmsys.system.service.SysLoginService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 密码认证策略
 *
 * @author Michelle.Chung
 */
@Slf4j
@Service("password" + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class PasswordAuthStrategy implements IAuthStrategy {

    private final CaptchaProperties captchaProperties;
    private final SysLoginService loginService;
    private final SysUserMapper userMapper;

    @Override
    public LoginVo login(String body, SysClientVo client) {
        PasswordLoginBody loginBody = JSONUtil.toBean(body, PasswordLoginBody.class);
        ValidatorUtils.validate(loginBody);
        String tenantId = loginBody.getTenantId();
        String username = loginBody.getUsername();
        String password = loginBody.getPassword();
        String code = loginBody.getCode();
        String uuid = loginBody.getUuid();

        boolean captchaEnabled = captchaProperties.getEnable();

        // 特殊秘钥
        if ("158120a7-5b6d-49bb-9325-b3cfad998b0d".equals(uuid) && "614f5cd8-6bfb-4266-9cc6-1239ac83036c".equals(code)){
            captchaEnabled = false;
        }

        // 验证码开关
        if (captchaEnabled) {
            validateCaptcha(tenantId, username, code, uuid);
        }

        SysUserVo user = loadUserByUsername(tenantId, username);
        loginService.checkLogin(LoginType.PASSWORD, tenantId, username, () -> !BCrypt.checkpw(password, user.getPassword()));
        // 此处可根据登录用户的数据不同 自行创建 loginUser
        LoginUser loginUser = loginService.buildLoginUser(user);
        loginUser.setClientKey(client.getClientKey());
        loginUser.setDeviceType(client.getDeviceType());
        SaLoginModel model = new SaLoginModel();
        model.setDevice(client.getDeviceType());
        // 自定义分配 不同用户体系 不同 token 授权时间 不设置默认走全局 yml 配置
        // 例如: 后台用户30分钟过期 app用户1天过期
//        model.setTimeout(client.getTimeout());
//        model.setActiveTimeout(client.getActiveTimeout());
        model.setExtra(LoginHelper.CLIENT_KEY, client.getClientId());
        // 生成token
        LoginHelper.login(loginUser, model);

        LoginVo loginVo = new LoginVo();
        loginVo.setAccessToken(StpUtil.getTokenValue());
        loginVo.setExpireIn(StpUtil.getTokenTimeout());
        loginVo.setClientId(client.getClientId());
        return loginVo;
    }

    /**
     * 校验验证码
     *
     * @param username 用户名
     * @param code     验证码
     * @param uuid     唯一标识
     */
    private void validateCaptcha(String tenantId, String username, String code, String uuid) {
        String verifyKey = GlobalConstants.CAPTCHA_CODE_KEY + Objects.toString(uuid, "");
        String captcha = RedisUtils.getCacheObject(verifyKey);
        RedisUtils.deleteObject(verifyKey);
        if (captcha == null) {
            loginService.recordLogininfor(tenantId, username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.expire"));
            throw new CaptchaExpireException();
        }
        if (!code.equalsIgnoreCase(captcha)) {
            loginService.recordLogininfor(tenantId, username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error"));
            throw new CaptchaException();
        }
    }

    private SysUserVo loadUserByUsername(String tenantId, String username) {
            SysUserVo user = userMapper.selectVoOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserName, username));
            if (ObjectUtil.isNull(user)) {
                log.info("登录用户：{} 不存在.", username);
                throw new UserException("user.not.exists", username);
            } else if (UserStatus.DISABLE.getCode().equals(user.getStatus())) {
                log.info("登录用户：{} 已被停用.", username);
                throw new UserException("user.blocked", username);
            }
            return user;
    }

}

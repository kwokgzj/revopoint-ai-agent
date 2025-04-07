package com.revopoint.ai.agent.bmsys.system.controller.auth;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.revopoint.ai.agent.bmsys.common.core.utils.MessageUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.ValidatorUtils;
import com.revopoint.ai.agent.bmsys.system.domain.bo.DingtalkLoginBo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.revopoint.ai.agent.bmsys.common.core.constant.UserConstants;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginBody;
import com.revopoint.ai.agent.bmsys.common.core.utils.*;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysClientVo;
import com.revopoint.ai.agent.bmsys.system.service.ISysClientService;
import com.revopoint.ai.agent.bmsys.system.domain.vo.LoginVo;
import com.revopoint.ai.agent.bmsys.system.service.IAuthStrategy;
import com.revopoint.ai.agent.bmsys.system.service.SysLoginService;
import org.springframework.web.bind.annotation.*;

/**
 * 认证
 *
 * @author Lion Li
 */
@Slf4j
@SaIgnore
@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final SysLoginService loginService;
    private final ISysClientService clientService;

    /**
     * 登录方法
     *
     * @param body 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public R<LoginVo> login(@RequestBody String body) {
        LoginBody loginBody = JSONUtil.toBean(body, LoginBody.class);
        ValidatorUtils.validate(loginBody);
        // 授权类型和客户端id
        String clientId = loginBody.getClientId();
        String grantType = loginBody.getGrantType();
        SysClientVo client = clientService.queryByClientId(clientId);
        // 查询不到 client 或 client 内不包含 grantType
        if (ObjectUtil.isNull(client) || !StringUtils.contains(client.getGrantType(), grantType)) {
            log.info("客户端id: {} 认证类型：{} 异常!.", clientId, grantType);
            return R.fail(MessageUtils.message("auth.grant.type.error"));
        } else if (!UserConstants.NORMAL.equals(client.getStatus())) {
            return R.fail(MessageUtils.message("auth.grant.type.blocked"));
        }
        // 登录
        LoginVo loginVo = IAuthStrategy.login(body, client, grantType);
        return R.ok(loginVo);
    }

    /**
     * 获取钉钉登录授权地址
     *
     * @param redirectUrl 登录成功后的跳转页面信息
     * @return
     */
    @GetMapping("/dingtalkLoginUrl")
    public R<String> getDingtalkLoginUrl(String redirectUrl) {
        return R.ok("SUCCESS", loginService.getDingtalkLoginUrl(redirectUrl));
    }

    /**
     * 退出登录
     */
    @PostMapping("/logout")
    public R<Void> logout() {
        loginService.logout();
        return R.ok("退出成功");
    }
}

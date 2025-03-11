package com.revopoint.ai.agent.bmsys.common.core.config;

import com.revopoint.ai.agent.bmsys.common.core.config.properties.UpdateNotifyProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 程序注解配置
 *
 * @author Lion Li
 */
@AutoConfiguration
// 表示通过aop框架暴露该代理对象,AopContext能够访问
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableAsync(proxyTargetClass = true)
@Import({UpdateNotifyProperties.class})
public class ApplicationConfig {

}

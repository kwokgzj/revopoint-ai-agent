# Revopoint 后台管理基线版本

项目基于ruoyi-plus进行二次开发，主要用于快速搭建后台管理系统。
具备的功能有：用户管理、角色管理、菜单管理、部门管理、字典管理、参数管理、操作日志、登录日志、在线用户、代码生成、多数据源等。

## 默认密码
admin/Bmsys_Revopoint3d

## 项目结构

[base-bmsys-admin](base-bmsys-admin) 后台管理模块主入口、配置文件等

[base-bmsys-common](base-bmsys-common) 除bom项目外，均为spring-boot-starter的项目，给后台管理系统提供基础能力。

[base-bmsys-modules](base-bmsys-modules) 后台管理系统的业务模块，新的业务模块应在此目录下创建，如：bmsys-modules-user、bmsys-modules-chat等

## 项目名和包名修改方式

### 项目名修改

全局查找`revopoint-ai-agent`并替换为新项目名

### 模块名修改

使用IntelliJ IDEA打开项目，在模块上右键使用`Refactor -> Rename`修改模块名，修改时选择“重命名模块和目录”。

### 包名修改

1. 在`base-bmsys-admin`模块中，使用`Refactor -> Rename`修改包名，修改时选择“所有目录”。
2. 全局查找`com.revopoint.ai.agent.bmsys`并替换为新包名。

## 多数据源与但数据源切换

默认为单数据源，但项目中已集成`sharding-jdbc`（5.4.1）。

若需要启用多数据源，在`application.yml`中配置多数据源:

```yaml
# 多数据源
spring.datasource:
  driver-class-name: org.apache.shardingsphere.driver.ShardingSphereDriver
  url: jdbc:shardingsphere:classpath:sharding-${spring.profiles.active}.yaml
  hikari:
    keepalive-time: 60000
    max-lifetime: 1500000
    maximum-pool-size: 10
    minimum-idle: 1
```

并在`resources`目录下创建`sharding-${spring.profiles.active}.yaml`文件，文件内容为多数据源配置。

配置请参考`sharding-jdbc` [官方文档](https://shardingsphere.apache.org/document/5.4.1/en/user-manual/shardingsphere-jdbc/yaml-config/)
进行配置。
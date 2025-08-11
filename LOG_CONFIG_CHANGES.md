# 日志配置变更说明

## 变更概述

本次变更主要实现了以下两个需求：

1. **为 `bmsys-modules-ai-client` 模块创建单独的日志文件**
2. **将所有错误日志冗余写入到一个单独的 error 日志文件中，同时保留包含所有日志的主日志文件**

## 日志文件结构

修改后，系统将生成以下日志文件：

```
${user.home}/logs/${spring.application.name}/
├── sys-all.log                    # 主日志文件（包含所有模块的所有级别日志）
├── ai-client.log                  # AI客户端模块专用日志文件
├── error.log                      # 错误日志文件（包含所有模块的ERROR级别日志）
└── his/                           # 历史日志文件夹
    ├── sys-all-2025-01-28.1.log.gz
    ├── ai-client-2025-01-28.1.log.gz
    └── error-2025-01-28.1.log.gz
```

## 配置详情

### 1. AI客户端模块日志配置

- **日志文件**: `ai-client.log`
- **包含内容**: 只包含 `com.revopoint.ai.agent.bmsys.client` 包下的所有日志
- **日志级别**: DEBUG及以上级别
- **配置属性**: `additivity="true"` 确保日志同时写入主日志文件

### 2. 错误日志配置

- **日志文件**: `error.log`
- **包含内容**: 所有模块的ERROR级别日志
- **过滤器**: 使用 `LevelFilter` 只记录ERROR级别日志

### 3. 主日志文件

- **日志文件**: `sys-all.log`
- **包含内容**: 所有模块的所有级别日志（保持原有功能不变）

## 日志轮转配置

所有日志文件都采用相同的轮转策略：

- **文件大小限制**: 20MB
- **保留天数**: 90天
- **压缩格式**: gzip
- **命名规则**: `{日志文件名}.{日期}.{序号}.gz`

## 性能优化

- 所有日志写入都采用异步方式（AsyncAppender）
- 队列大小：256
- 不丢弃任何级别的日志（discardingThreshold=0）
- 包含调用者信息（includeCallerData=true）

## 测试验证

创建了测试控制器 `LogTestController`，可通过以下接口测试日志配置：

```
GET /api/test/log
```

该接口会输出不同级别的日志，用于验证：
- AI客户端日志是否正确写入 `ai-client.log`
- 错误日志是否正确写入 `error.log`
- 所有日志是否正确写入 `sys-all.log`

## Docker 部署注意事项

在Docker环境中，日志文件将输出到容器内的 `/logs/${SERVICE_NAME}/` 目录，通过volume映射到宿主机的 `/docker/revopoint-ai-agent/logs/` 目录。

## 兼容性说明

- 本次变更完全兼容现有的日志配置
- 原有的 `sys-all.log` 文件功能保持不变
- 新增的日志文件不会影响现有的日志查看和分析流程

## 配置文件位置

- **主配置文件**: `base-bmsys-admin/src/main/resources/logback-spring.xml`
- **测试控制器**: `base-bmsys-modules/bmsys-modules-ai-client/src/main/java/com/revopoint/ai/agent/bmsys/client/test/LogTestController.java` 
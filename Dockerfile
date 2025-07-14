FROM registry.cn-shenzhen.aliyuncs.com/revopoint-cloud/zulu-openjdk-debian:17.0.11

MAINTAINER java@Revopoint

RUN mkdir -p /logs  \
    /temp  \
    /skywalking \
    /cloud

WORKDIR /cloud

ENV SERVER_PORT=10021 \
    XXL_EXECUTOR_PORT=10022 \
    SERVICE_NAME="revopoint-ai-agent" \
    # JASYPT参数加密的密钥
    JASYPT_PASSWORD="Revopoint^3d_Bmsys" \
    # profile.active
    SPRING_PROFILES_ACTIVE="test" \
    # JVM相关的参数
    JAVA_OPTS="" \
    JVM_XMX="256m" \
    JVM_XMS="256m" \
    JVM_XSS="512k" \
    # 其他系统配置
    TZ="Asia/Shanghai" \
    LANG=C.UTF-8 \
    LC_ALL=C.UTF-8\
    CLOUD_VERSION="1.0.0"

# 暴露web端口
EXPOSE ${SERVER_PORT}
EXPOSE ${XXL_EXECUTOR_PORT}

ADD base-bmsys-admin/target/${SERVICE_NAME}.jar ./${SERVICE_NAME}.jar

ENTRYPOINT java \
           -Xmx${JVM_XMX} -Xms${JVM_XMS} -Xss${JVM_XSS} ${JAVA_OPTS}  \
           -Djava.security.egd=file:/dev/./urandom -Dserver.port=${SERVER_PORT} \
           -Dxxl.job.executor.port=${XXL_EXECUTOR_PORT} \
           -Dspring.profiles.active=${SPRING_PROFILES_ACTIVE} \
           -Djasypt.encryptor.password="${JASYPT_PASSWORD}" \
           # 配置日志信息
           -Dlogging.file.name="/logs/${SERVICE_NAME}/sys-all.log" \
           -Dlogging.logback.rollingpolicy.file-name-pattern="/logs/${SERVICE_NAME}/his/sys-all-%d{yyyy-MM-dd}.%i.log.gz" \
           --add-opens java.base/java.lang=ALL-UNNAMED \
           --add-opens java.base/java.lang.reflect=ALL-UNNAMED \
           --add-opens java.base/java.io=ALL-UNNAMED \
           --add-opens java.base/java.util=ALL-UNNAMED \
           -XX:+HeapDumpOnOutOfMemoryError -XX:+UseG1GC \
           -jar ${SERVICE_NAME}.jar


#!/bin/bash

echo "启动开发环境..."
export SPRING_PROFILES_ACTIVE=dev
export DEBUG=true

# 设置JVM参数
JVM_OPTS="-Xmx1g -Xms512m -Dspring.profiles.active=dev"

# 启用热重载
DEV_OPTS="-Dspring.devtools.restart.enabled=true -Dspring.devtools.livereload.enabled=true"

echo "JVM参数: $JVM_OPTS $DEV_OPTS"
echo

./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="$JVM_OPTS $DEV_OPTS"
# 基于OpenJDK 11镜像
FROM openjdk:11-jre-slim

# 维护者信息
MAINTAINER Hospital Management System

# 设置工作目录
WORKDIR /app

# 复制JAR文件到容器
COPY backend/target/his-system-1.0.0.jar app.jar

# 复制配置文件
COPY backend/src/main/resources/application.yml application.yml
COPY backend/src/main/resources/application-prod.yml application-prod.yml

# 设置环境变量
ENV JAVA_OPTS="-Xmx512m -Xms256m"
ENV SPRING_PROFILES_ACTIVE=prod
ENV JWT_SECRET=${JWT_SECRET:-default-secret-key}

# 暴露端口
EXPOSE 8080

# 健康检查
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

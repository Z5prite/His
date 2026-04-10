#!/bin/bash

# 部署脚本

echo "===== 医院门诊管理系统部署脚本 ====="

# 检查Docker是否安装
if ! command -v docker &> /dev/null; then
    echo "错误: Docker未安装，请先安装Docker"
    exit 1
fi

# 检查Docker Compose是否安装
if ! command -v docker-compose &> /dev/null; then
    echo "错误: Docker Compose未安装，请先安装Docker Compose"
    exit 1
fi

# 构建后端JAR包
echo "\n===== 构建后端JAR包 ====="
cd backend
mvn clean package -DskipTests

if [ $? -ne 0 ]; then
    echo "错误: 后端构建失败"
    exit 1
fi
cd ..

# 构建Docker镜像
echo "\n===== 构建Docker镜像 ====="
docker-compose build

if [ $? -ne 0 ]; then
    echo "错误: Docker镜像构建失败"
    exit 1
fi

# 启动Docker容器
echo "\n===== 启动Docker容器 ====="
docker-compose up -d

if [ $? -ne 0 ]; then
    echo "错误: Docker容器启动失败"
    exit 1
fi

# 检查容器状态
echo "\n===== 检查容器状态 ====="
docker-compose ps

# 显示部署信息
echo "\n===== 部署完成 ====="
echo "前端服务: http://localhost"
echo "后端API: http://localhost:8080/api"
echo "数据库: mysql://localhost:3306/his_db"
echo "\n部署成功！请访问 http://localhost 查看系统"

# 提示配置域名和SSL
echo "\n===== 配置提示 ====="
echo "1. 配置域名：将域名A记录指向服务器IP"
echo "2. 配置SSL：使用Certbot获取SSL证书"
echo "3. 配置Nginx：修改nginx.conf中的server_name"
echo "4. 配置监控：使用Prometheus和Grafana"
echo "5. 配置日志：使用ELK Stack"

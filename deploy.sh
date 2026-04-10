#!/bin/bash

# HIS医院门诊管理系统 - VPS部署脚本

set -e

echo "======================================"
echo "HIS医院门诊管理系统 VPS部署脚本"
echo "======================================"

# 配置变量
APP_NAME="his-system"
APP_VERSION="1.0.0"
APP_PORT="8080"
DB_HOST="localhost"
DB_PORT="3306"
DB_NAME="his_db"
DB_USER="root"
REDIS_HOST="localhost"
REDIS_PORT="6379"

# 颜色输出
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

log_info() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

log_warn() {
    echo -e "${YELLOW}[WARN]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# 检查root权限
if [ "$EUID" -ne 0 ]; then
    log_warn "建议使用root权限运行此脚本"
fi

# 检查Java
if ! command -v java &> /dev/null; then
    log_error "Java未安装，请先安装JDK 11"
    exit 1
fi

java_version=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2)
log_info "检测到Java版本: $java_version"

# 检查MySQL
if ! command -v mysql &> /dev/null; then
    log_warn "MySQL客户端未安装"
fi

# 检查Redis
if ! command -v redis-cli &> /dev/null; then
    log_warn "Redis客户端未安装"
fi

# 获取脚本所在目录
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BACKEND_DIR="$SCRIPT_DIR/backend"
FRONTEND_DIR="$SCRIPT_DIR/frontend"

log_info "项目目录: $SCRIPT_DIR"

# 1. 构建后端
log_info "正在构建后端..."
cd "$BACKEND_DIR"

if [ -f "mvnw" ]; then
    chmod +x mvnw
    ./mvnw clean package -DskipTests
else
    mvn clean package -DskipTests
fi

if [ $? -eq 0 ]; then
    log_info "后端构建成功"
else
    log_error "后端构建失败"
    exit 1
fi

# 2. 构建前端
log_info "正在构建前端..."
cd "$FRONTEND_DIR"

if [ -d "dist" ]; then
    rm -rf dist
fi

npm install
npm run build

if [ $? -eq 0 ]; then
    log_info "前端构建成功"
else
    log_error "前端构建失败"
    exit 1
fi

# 3. 创建部署目录
DEPLOY_DIR="/opt/his"
log_info "创建部署目录: $DEPLOY_DIR"
mkdir -p "$DEPLOY_DIR"

# 4. 复制文件
log_info "复制文件到部署目录..."
cp -r "$BACKEND_DIR/target/$APP_NAME-$APP_VERSION.jar" "$DEPLOY_DIR/"
cp -r "$FRONTEND_DIR/dist" "$DEPLOY_DIR/frontend"

# 5. 创建环境变量文件
log_info "创建环境变量文件..."
cat > "$DEPLOY_DIR/.env" << EOF
# 数据库配置
DB_HOST=$DB_HOST
DB_PORT=$DB_PORT
DB_NAME=$DB_NAME
DB_USERNAME=$DB_USER
DB_PASSWORD=your_secure_password_here

# Redis配置
REDIS_HOST=$REDIS_HOST
REDIS_PORT=$REDIS_PORT
REDIS_PASSWORD=

# JWT密钥（请修改为安全的随机字符串）
JWT_SECRET=your_secure_jwt_secret_here_at_least_32_characters

# AI服务配置（可选）
OPENAI_API_KEY=
EOF

# 6. 创建systemd服务文件
log_info "创建systemd服务文件..."
cat > /etc/systemd/system/his.service << EOF
[Unit]
Description=HIS Hospital Management System
After=network.target mysql.service redis.service
Wants=mysql.service redis.service

[Service]
Type=simple
User=root
WorkingDirectory=$DEPLOY_DIR
EnvironmentFile=$DEPLOY_DIR/.env
ExecStart=/usr/bin/java -jar $APP_NAME-$APP_VERSION.jar --spring.profiles.active=prod
ExecStop=/bin/kill -TERM \$MAINPID
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF

# 7. 安装Nginx
log_info "检查Nginx安装状态..."
if command -v nginx &> /dev/null; then
    log_info "Nginx已安装"
else
    log_info "安装Nginx..."
    apt-get update
    apt-get install -y nginx
fi

# 8. 配置Nginx
log_info "配置Nginx..."
cat > /etc/nginx/sites-available/his << EOF
server {
    listen 80;
    server_name _;

    # 前端静态文件
    location / {
        root $DEPLOY_DIR/frontend;
        index index.html;
        try_files \$uri \$uri/ /index.html;
    }

    # API代理
    location /api {
        proxy_pass http://127.0.0.1:$APP_PORT;
        proxy_set_header Host \$host;
        proxy_set_header X-Real-IP \$remote_addr;
        proxy_set_header X-Forwarded-For \$proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto \$scheme;
    }

    # Swagger文档（可选）
    location /swagger-ui/ {
        proxy_pass http://127.0.0.1:$APP_PORT;
        proxy_set_header Host \$host;
        proxy_set_header X-Real-IP \$remote_addr;
    }
}
EOF

# 启用站点
ln -sf /etc/nginx/sites-available/his /etc/nginx/sites-enabled/his

# 测试Nginx配置
nginx -t

# 9. 初始化数据库
log_info "初始化数据库..."
read -p "请输入MySQL root密码: " -s DB_ROOT_PASS
echo ""

mysql -h "$DB_HOST" -u root -p"$DB_ROOT_PASS" < "$SCRIPT_DIR/database/init.sql"
log_info "数据库初始化完成"

# 10. 启动服务
log_info "启动服务..."
systemctl daemon-reload
systemctl enable his
systemctl restart his
systemctl restart nginx

# 检查服务状态
sleep 3
if systemctl is-active --quiet his; then
    log_info "后端服务启动成功"
else
    log_error "后端服务启动失败，请检查日志"
    journalctl -u his -n 50
fi

if systemctl is-active --quiet nginx; then
    log_info "Nginx启动成功"
else
    log_error "Nginx启动失败"
fi

echo ""
echo "======================================"
echo "部署完成！"
echo "======================================"
echo ""
echo "访问地址: http://your_server_ip/"
echo "API地址: http://your_server_ip/api"
echo ""
echo "默认管理员账号:"
echo "  用户名: admin"
echo "  密码: admin123"
echo ""
echo "重要安全建议:"
echo "1. 修改数据库密码"
echo "2. 修改JWT密钥"
echo "3. 配置HTTPS证书"
echo "4. 启用防火墙"
echo ""
echo "常用命令:"
echo "  查看后端日志: journalctl -u his -f"
echo "  重启后端: systemctl restart his"
echo "  重启nginx: systemctl restart nginx"
echo "======================================"

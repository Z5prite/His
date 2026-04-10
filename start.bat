@echo off
chcp 65001 >nul
echo ======================================
echo HIS医院门诊管理系统 - 本地开发启动脚本
echo ======================================
echo.

:check_java
java -version >nul 2>&1
if errorlevel 1 (
    echo [错误] Java未安装，请先安装JDK 11或更高版本
    pause
    exit /b 1
)
echo [检查] Java已安装

:check_maven
mvn -version >nul 2>&1
if errorlevel 1 (
    echo [警告] Maven未安装，后端可能无法构建
) else (
    echo [检查] Maven已安装
)

:check_mysql
mysql --version >nul 2>&1
if errorlevel 1 (
    echo [警告] MySQL客户端未安装
) else (
    echo [检查] MySQL客户端已安装
)

echo.
echo ======================================
echo 选择操作:
echo ======================================
echo 1. 启动完整开发环境（前后端+数据库）
echo 2. 仅启动后端服务
echo 3. 仅启动前端开发服务器
echo 4. 构建生产版本
echo 5. 初始化数据库
echo 6. 退出
echo ======================================
echo.

set /p choice=请输入选项 (1-6):

if "%choice%"=="1" goto start_all
if "%choice%"=="2" goto start_backend
if "%choice%"=="3" goto start_frontend
if "%choice%"=="4" goto build_prod
if "%choice%"=="5" goto init_db
if "%choice%"=="6" goto end

:start_all
echo.
echo [启动] 启动完整开发环境...
echo.

:: 启动MySQL（如果已安装）
net start | findstr "MySQL" >nul
if %errorlevel%==0 (
    echo [启动] MySQL服务已在运行
) else (
    echo [跳过] MySQL未安装或未启动
)

:: 启动Redis（如果已安装）
net start | findstr "Redis" >nul
if %errorlevel%==0 (
    echo [启动] Redis服务已在运行
) else (
    echo [跳过] Redis未安装或未启动
)

:: 启动后端
echo.
echo [启动] 启动后端服务...
cd /d %~dp0backend
start "HIS Backend" cmd /k "mvn spring-boot:run"

:: 等待后端启动
timeout /t 10 /nobreak >nul

:: 启动前端
echo [启动] 启动前端开发服务器...
cd /d %~dp0frontend
start "HIS Frontend" cmd /k "npm run dev"

echo.
echo [完成] 所有服务已启动！
echo 前端地址: http://localhost:3000
echo 后端地址: http://localhost:8080
echo.
echo 管理员账号: admin / admin123
echo.
pause
goto end

:start_backend
echo.
echo [启动] 启动后端服务...
cd /d %~dp0backend
start "HIS Backend" cmd /k "mvn spring-boot:run"
echo.
echo 后端地址: http://localhost:8080
echo.
pause
goto end

:start_frontend
echo.
echo [启动] 启动前端开发服务器...
cd /d %~dp0frontend
start "HIS Frontend" cmd /k "npm run dev"
echo.
echo 前端地址: http://localhost:3000
echo.
pause
goto end

:build_prod
echo.
echo [构建] 构建生产版本...
echo.

:: 构建后端
echo [构建] 打包后端...
cd /d %~dp0backend
call mvn clean package -DskipTests
if %errorlevel%==0 (
    echo [成功] 后端打包完成
) else (
    echo [失败] 后端打包失败
    pause
    exit /b 1
)

:: 构建前端
echo.
echo [构建] 打包前端...
cd /d %~dp0frontend
call npm install
call npm run build
if %errorlevel%==0 (
    echo [成功] 前端打包完成
) else (
    echo [失败] 前端打包失败
    pause
    exit /b 1
)

echo.
echo [完成] 生产版本构建完成！
echo 后端JAR: backend\target\his-system-1.0.0.jar
echo 前端dist: frontend\dist
echo.
pause
goto end

:init_db
echo.
echo [初始化] 数据库初始化向导
echo.
set /p db_host=数据库主机 (默认localhost):
set /p db_port=数据库端口 (默认3306):
set /p db_user=数据库用户名 (默认root):
set /p db_pass=数据库密码:

if "%db_host%"=="" set db_host=localhost
if "%db_port%"=="" set db_port=3306
if "%db_user%"=="" set db_user=root

echo.
echo [初始化] 开始导入数据库...
mysql -h %db_host% -P %db_port% -u %db_user% -p%db_pass% < "%~dp0database\init.sql"

if %errorlevel%==0 (
    echo [成功] 数据库初始化完成！
) else (
    echo [失败] 数据库初始化失败，请检查配置
)
echo.
pause
goto end

:end
exit /b 0

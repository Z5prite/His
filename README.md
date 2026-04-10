# 医院门诊管理系统

医院门诊管理系统是一个基于Spring Boot和Vue 3的现代化医疗管理系统，用于管理医院门诊的日常运营，包括患者管理、挂号管理、病历管理、处方管理、支付管理等功能。

## 功能特点

### 核心功能
- **用户管理**：用户注册、登录、权限控制
- **角色管理**：角色创建、权限分配
- **权限管理**：基于RBAC的权限控制系统
- **患者管理**：患者信息录入、查询、修改
- **挂号管理**：挂号预约、状态管理
- **病历管理**：电子病历记录、查询
- **处方管理**：处方开具、药品管理
- **支付管理**：费用结算、支付记录
- **科室管理**：科室信息管理
- **医生管理**：医生信息管理、排班
- **药品管理**：药品信息、库存管理
- **检查项目管理**：检查项目设置、价格管理
- **治疗项目管理**：治疗项目设置、价格管理
- **系统管理**：系统参数配置、操作日志、审计记录
- **数据统计**：系统运行数据统计、分析

### 技术特点
- **前后端分离**：Spring Boot后端 + Vue 3前端
- **权限控制**：基于JWT的认证 + RBAC权限管理
- **数据库**：MySQL 8.0
- **缓存**：Redis（可选）
- **API文档**：完整的RESTful API接口文档
- **安全性**：密码加密、JWT密钥环境变量配置
- **可扩展性**：模块化设计，易于扩展

## 技术栈

### 后端
- **框架**：Spring Boot 2.7.14
- **ORM**：MyBatis 2.3.1
- **数据库**：MySQL 8.0
- **认证**：JWT
- **日志**：SLF4J + Logback
- **构建工具**：Maven

### 前端
- **框架**：Vue 3.3.4
- **UI库**：Element Plus 2.3.14
- **状态管理**：Pinia
- **路由**：Vue Router
- **HTTP客户端**：Axios
- **构建工具**：Vite

## 系统架构

### 后端架构
- **Controller**：处理HTTP请求，返回响应
- **Service**：业务逻辑层
- **Mapper**：数据访问层
- **Entity**：实体类
- **Interceptor**：拦截器（JWT认证）
- **Config**：配置类
- **Common**：通用工具类

### 前端架构
- **Views**：页面组件
- **Components**：通用组件
- **Store**：状态管理
- **Router**：路由配置
- **Utils**：工具函数
- **API**：接口调用

## 安装部署

### 环境要求
- **JDK**：1.8+（推荐11）
- **MySQL**：8.0+
- **Node.js**：14.0+（推荐16.0+）
- **Maven**：3.6+（后端构建）
- **Git**：版本控制

### 后端部署
1. **克隆代码**
   ```bash
   git clone https://github.com/Z5prite/His.git
   cd His/backend
   ```

2. **配置数据库**
   - 创建数据库 `his_db`
   - 导入数据库初始化脚本：`database/init.sql`

3. **配置环境变量**
   - 设置JWT密钥：`export JWT_SECRET=your-secret-key`（生产环境）

4. **构建项目**
   ```bash
   mvn clean package
   ```

5. **运行项目**
   ```bash
   java -jar target/his-system-1.0.0.jar
   ```

### 前端部署
1. **进入前端目录**
   ```bash
   cd His/frontend
   ```

2. **安装依赖**
   ```bash
   npm install
   ```

3. **构建项目**
   ```bash
   npm run build
   ```

4. **部署到Nginx**
   - 将 `dist` 目录下的文件复制到Nginx的 `html` 目录
   - 配置Nginx反向代理

## API接口文档

完整的API接口文档请查看：[API文档.md](API文档.md)

## 系统截图

### 登录页面
![登录页面](https://neeko-copilot.bytedance.net/api/text2image?prompt=hospital%20management%20system%20login%20page&size=landscape_16_9)

### 仪表盘
![仪表盘](https://neeko-copilot.bytedance.net/api/text2image?prompt=hospital%20management%20system%20dashboard&size=landscape_16_9)

### 患者管理
![患者管理](https://neeko-copilot.bytedance.net/api/text2image?prompt=hospital%20management%20system%20patient%20management&size=landscape_16_9)

### 挂号管理
![挂号管理](https://neeko-copilot.bytedance.net/api/text2image?prompt=hospital%20management%20system%20registration%20management&size=landscape_16_9)

## 项目结构

```
His/
├── backend/               # 后端代码
│   ├── src/main/java/com/neutech/his/  # 后端Java代码
│   │   ├── controller/    # 控制器
│   │   ├── service/       # 服务层
│   │   ├── mapper/        # 数据访问层
│   │   ├── entity/        # 实体类
│   │   ├── interceptor/   # 拦截器
│   │   ├── config/        # 配置类
│   │   └── common/        # 通用工具类
│   ├── src/main/resources/  # 资源文件
│   │   ├── mapper/        # MyBatis映射文件
│   │   └── application.yml  # 配置文件
│   └── pom.xml            # Maven配置
├── frontend/              # 前端代码
│   ├── src/               # 前端源代码
│   │   ├── views/         # 页面组件
│   │   ├── components/    # 通用组件
│   │   ├── store/         # 状态管理
│   │   ├── router/        # 路由配置
│   │   ├── utils/         # 工具函数
│   │   └── api/           # 接口调用
│   ├── public/            # 静态资源
│   ├── package.json       # 依赖配置
│   └── vite.config.js     # Vite配置
├── database/              # 数据库相关
│   └── init.sql           # 数据库初始化脚本
├── chatbot/               # 智能客服模块
├── API文档.md             # API接口文档
├── README.md              # 项目说明
└── deploy.sh              # 部署脚本
```

## 开发指南

### 后端开发
1. **IDE推荐**：IntelliJ IDEA
2. **代码规范**：遵循Java Coding Standards
3. **测试**：使用JUnit进行单元测试
4. **提交规范**：使用Git Commit Message Conventions

### 前端开发
1. **IDE推荐**：Visual Studio Code
2. **代码规范**：遵循ESLint和Prettier
3. **测试**：使用Vitest进行单元测试
4. **提交规范**：使用Git Commit Message Conventions

## 安全注意事项

1. **JWT密钥**：生产环境必须设置环境变量 `JWT_SECRET`
2. **密码加密**：使用BCrypt进行密码加密
3. **SQL注入**：使用MyBatis参数化查询
4. **XSS攻击**：前端使用Element Plus的安全输入组件
5. **CSRF攻击**：使用JWT令牌验证

## 许可证

本项目采用 MIT 许可证，详情请查看 [LICENSE](LICENSE) 文件。

## 联系方式

- **项目地址**：[https://github.com/Z5prite/His](https://github.com/Z5prite/His)
- **问题反馈**：请在GitHub Issues中提交
- **技术支持**：如有技术问题，请联系项目维护者

## 更新日志

### v1.0.0 (2026-04-10)
- ✅ 完成系统核心功能开发
- ✅ 修复内存存储用户数据问题
- ✅ 修复硬编码角色映射问题
- ✅ 修复类型转换异常风险
- ✅ 修复内部类定义规范问题
- ✅ 修复权限树硬编码问题
- ✅ 修复系统参数和日志内存存储问题
- ✅ 统一错误响应格式
- ✅ 修复JWT拦截器依赖注入问题
- ✅ 修复JWT密钥硬编码安全风险
- ✅ 生成完整的API接口文档
- ✅ 项目部署到GitHub
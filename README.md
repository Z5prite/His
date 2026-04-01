# 医院门诊管理系统 (HIS)

## 项目简介

基于语雀文档开发的完整医院门诊管理系统，采用前后端分离架构，实现了从患者挂号到诊断缴费的一整套门诊业务流程。

## 技术栈

### 后端
- Spring Boot 2.7.14
- MyBatis 2.3.1
- MySQL 8.0
- Druid 数据库连接池

### 前端
- Vue 3.3.4
- Vue Router 4.2.4
- Element Plus 2.3.14
- Axios 1.5.0
- Vite 4.4.9

## 功能模块

### 1. 患者管理
- 患者信息登记
- 患者信息查询
- 患者信息编辑和删除

### 2. 挂号管理
- 现场挂号
- 退号功能
- 挂号信息查询
- 挂号状态管理

### 3. 病历管理
- 病历创建和编辑
- 主诉、现病史、既往史记录
- 体格检查记录
- 诊断结果和医嘱

### 4. 处方管理
- 处方开具
- 处方明细管理
- 处方状态跟踪

### 5. 检查管理
- 检查项目开具
- 检查结果录入
- 检查状态管理

### 6. 检验管理
- 检验项目开具
- 检验结果录入
- 检验状态管理

### 7. 处置管理
- 处置项目开具
- 处置结果录入
- 处置状态管理

### 8. 缴费管理
- 门诊收费
- 缴费明细管理
- 支付方式管理
- 找零计算

### 9. 药品管理
- 药品信息维护
- 库存管理
- 药品入库和出库

### 10. 医生管理
- 医生信息维护
- 医生排班管理
- 医生状态管理

### 11. 科室管理
- 科室信息维护
- 科室分类管理

## 数据库设计

系统包含12张核心表：

- t_department - 科室表
- t_doctor - 医生表
- t_patient - 患者表
- t_doctor_schedule - 医生排班表
- t_registration - 挂号表
- t_medical_record - 病历表
- t_medicine - 药品表
- t_prescription - 处方表
- t_prescription_item - 处方明细表
- t_inspection - 检查表
- t_test - 检验表
- t_treatment - 处置表
- t_payment - 缴费表
- t_payment_item - 缴费明细表

## 项目结构

```
His/
├── backend/                    # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/neutech/his/
│   │   │   │       ├── common/      # 通用类
│   │   │   │       ├── controller/  # 控制器层
│   │   │   │       ├── entity/      # 实体类
│   │   │   │       ├── mapper/      # 数据访问层
│   │   │   │       └── service/    # 业务逻辑层
│   │   │   └── resources/
│   │   │       ├── mapper/         # MyBatis映射文件
│   │   │       └── application.yml # 配置文件
│   │   └── test/
│   └── pom.xml
├── frontend/                   # 前端项目
│   ├── src/
│   │   ├── views/             # 页面组件
│   │   ├── router/            # 路由配置
│   │   ├── utils/             # 工具类
│   │   ├── App.vue            # 根组件
│   │   └── main.js            # 入口文件
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
└── database/                  # 数据库脚本
    └── init.sql
```

## 快速开始

### 1. 数据库初始化

```bash
# 创建数据库
mysql -u root -p < database/init.sql
```

### 2. 后端启动

```bash
cd backend

# 修改配置文件
# 编辑 src/main/resources/application.yml
# 修改数据库连接信息

# 启动后端服务
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 3. 前端启动

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端服务将在 http://localhost:3000 启动

## API接口文档

### 患者管理
- POST /api/patient/add - 新增患者
- POST /api/patient/update - 更新患者
- DELETE /api/patient/delete/{id} - 删除患者
- GET /api/patient/get/{id} - 获取患者详情
- GET /api/patient/list - 获取患者列表
- GET /api/patient/search - 搜索患者

### 挂号管理
- POST /api/registration/add - 新增挂号
- POST /api/registration/update - 更新挂号
- POST /api/registration/cancel/{id} - 退号
- GET /api/registration/get/{id} - 获取挂号详情
- GET /api/registration/listByPatient/{patientId} - 获取患者挂号列表
- GET /api/registration/listByDoctor/{doctorId} - 获取医生挂号列表
- GET /api/registration/listByDate/{date} - 获取日期挂号列表

### 病历管理
- POST /api/medicalRecord/add - 新增病历
- POST /api/medicalRecord/update - 更新病历
- DELETE /api/medicalRecord/delete/{id} - 删除病历
- GET /api/medicalRecord/get/{id} - 获取病历详情
- GET /api/medicalRecord/listByPatient/{patientId} - 获取患者病历列表
- GET /api/medicalRecord/listByDoctor/{doctorId} - 获取医生病历列表

### 其他模块
- 处方管理: /api/prescription/*
- 检查管理: /api/inspection/*
- 检验管理: /api/test/*
- 处置管理: /api/treatment/*
- 缴费管理: /api/payment/*
- 药品管理: /api/medicine/*
- 医生管理: /api/doctor/*
- 科室管理: /api/department/*

## 系统特点

1. **完整的业务流程**：覆盖门诊从挂号到缴费的完整流程
2. **模块化设计**：各功能模块独立，易于维护和扩展
3. **前后端分离**：采用RESTful API，前后端独立部署
4. **响应式界面**：基于Element Plus，界面美观易用
5. **数据安全**：支持事务管理，保证数据一致性

## 开发规范

### 后端开发规范
- 遵循RESTful API设计规范
- 使用统一的响应格式 Result<T>
- 所有Service层方法添加 @Transactional 注解
- 使用Lombok简化代码

### 前端开发规范
- 使用Vue 3 Composition API
- 组件命名采用大驼峰命名法
- 使用Element Plus组件库
- 统一的错误处理和提示

## 注意事项

1. 首次运行前请确保MySQL数据库已安装并启动
2. 修改数据库连接信息后重启后端服务
3. 前端开发服务器默认端口为3000，后端默认端口为8080
4. 系统默认包含部分测试数据，可在init.sql中查看

## 许可证

本项目仅供学习和参考使用。

## 联系方式

如有问题，请联系开发团队。
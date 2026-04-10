CREATE DATABASE IF NOT EXISTS his_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE his_db;

DROP TABLE IF EXISTS t_prescription_item;
DROP TABLE IF EXISTS t_prescription;
DROP TABLE IF EXISTS t_medical_record;
DROP TABLE IF EXISTS t_registration;
DROP TABLE IF EXISTS t_doctor_schedule;
DROP TABLE IF EXISTS t_doctor;
DROP TABLE IF EXISTS t_patient;
DROP TABLE IF EXISTS t_department;
DROP TABLE IF EXISTS t_medicine;
DROP TABLE IF EXISTS t_inspection;
DROP TABLE IF EXISTS t_test;
DROP TABLE IF EXISTS t_treatment;
DROP TABLE IF EXISTS t_payment;
DROP TABLE IF EXISTS t_payment_item;

CREATE TABLE t_department (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '科室ID',
    dept_name VARCHAR(50) NOT NULL COMMENT '科室名称',
    dept_code VARCHAR(20) NOT NULL UNIQUE COMMENT '科室编码',
    dept_type VARCHAR(20) COMMENT '科室类型',
    location VARCHAR(100) COMMENT '科室位置',
    phone VARCHAR(20) COMMENT '联系电话',
    description TEXT COMMENT '科室描述',
    status TINYINT DEFAULT 1 COMMENT '状态：1启用 0停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='科室表';

CREATE TABLE t_doctor (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '医生ID',
    doctor_no VARCHAR(20) NOT NULL UNIQUE COMMENT '医生工号',
    name VARCHAR(50) NOT NULL COMMENT '医生姓名',
    gender TINYINT COMMENT '性别：1男 2女',
    age INT COMMENT '年龄',
    phone VARCHAR(20) COMMENT '联系电话',
    dept_id BIGINT COMMENT '所属科室ID',
    title VARCHAR(20) COMMENT '职称',
    specialty VARCHAR(100) COMMENT '专业特长',
    status TINYINT DEFAULT 1 COMMENT '状态：1在职 0离职',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (dept_id) REFERENCES t_department(id)
) COMMENT='医生表';

CREATE TABLE t_patient (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '患者ID',
    patient_no VARCHAR(20) NOT NULL UNIQUE COMMENT '患者编号',
    name VARCHAR(50) NOT NULL COMMENT '患者姓名',
    gender TINYINT COMMENT '性别：1男 2女',
    age INT COMMENT '年龄',
    id_card VARCHAR(18) COMMENT '身份证号',
    phone VARCHAR(20) COMMENT '联系电话',
    address VARCHAR(200) COMMENT '家庭住址',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='患者表';

CREATE TABLE t_doctor_schedule (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '排班ID',
    doctor_id BIGINT NOT NULL COMMENT '医生ID',
    schedule_date DATE NOT NULL COMMENT '排班日期',
    time_period VARCHAR(20) COMMENT '时间段：上午/下午/晚上',
    max_patients INT DEFAULT 50 COMMENT '最大接诊人数',
    current_patients INT DEFAULT 0 COMMENT '当前已挂号人数',
    status TINYINT DEFAULT 1 COMMENT '状态：1可预约 0已满',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id)
) COMMENT='医生排班表';

CREATE TABLE t_registration (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '挂号ID',
    reg_no VARCHAR(20) NOT NULL UNIQUE COMMENT '挂号单号',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    doctor_id BIGINT NOT NULL COMMENT '医生ID',
    schedule_id BIGINT NOT NULL COMMENT '排班ID',
    dept_id BIGINT COMMENT '科室ID',
    reg_date DATE NOT NULL COMMENT '挂号日期',
    time_period VARCHAR(20) COMMENT '时间段',
    reg_fee DECIMAL(10,2) DEFAULT 10.00 COMMENT '挂号费',
    status TINYINT DEFAULT 1 COMMENT '状态：1待就诊 2就诊中 3已完成 4已退号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES t_patient(id),
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id),
    FOREIGN KEY (schedule_id) REFERENCES t_doctor_schedule(id)
) COMMENT='挂号表';

CREATE TABLE t_medical_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '病历ID',
    record_no VARCHAR(20) NOT NULL UNIQUE COMMENT '病历号',
    reg_id BIGINT NOT NULL COMMENT '挂号ID',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    doctor_id BIGINT NOT NULL COMMENT '医生ID',
    dept_id BIGINT COMMENT '科室ID',
    chief_complaint TEXT COMMENT '主诉',
    present_illness TEXT COMMENT '现病史',
    past_history TEXT COMMENT '既往史',
    physical_exam TEXT COMMENT '体格检查',
    diagnosis TEXT COMMENT '诊断结果',
    advice TEXT COMMENT '医嘱',
    status TINYINT DEFAULT 1 COMMENT '状态：1未完成 2已完成',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (reg_id) REFERENCES t_registration(id),
    FOREIGN KEY (patient_id) REFERENCES t_patient(id),
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id)
) COMMENT='病历表';

CREATE TABLE t_medicine (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '药品ID',
    medicine_no VARCHAR(20) NOT NULL UNIQUE COMMENT '药品编码',
    name VARCHAR(100) NOT NULL COMMENT '药品名称',
    specification VARCHAR(50) COMMENT '规格',
    unit VARCHAR(10) COMMENT '单位',
    price DECIMAL(10,2) NOT NULL COMMENT '单价',
    stock INT DEFAULT 0 COMMENT '库存数量',
    manufacturer VARCHAR(100) COMMENT '生产厂家',
    category VARCHAR(50) COMMENT '药品类别',
    status TINYINT DEFAULT 1 COMMENT '状态：1可用 0停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='药品表';

CREATE TABLE t_prescription (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '处方ID',
    prescription_no VARCHAR(20) NOT NULL UNIQUE COMMENT '处方号',
    record_id BIGINT NOT NULL COMMENT '病历ID',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    doctor_id BIGINT NOT NULL COMMENT '医生ID',
    total_amount DECIMAL(10,2) DEFAULT 0.00 COMMENT '总金额',
    status TINYINT DEFAULT 1 COMMENT '状态：1未缴费 2已缴费 3已发药',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (record_id) REFERENCES t_medical_record(id),
    FOREIGN KEY (patient_id) REFERENCES t_patient(id),
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id)
) COMMENT='处方表';

CREATE TABLE t_prescription_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '处方明细ID',
    prescription_id BIGINT NOT NULL COMMENT '处方ID',
    medicine_id BIGINT NOT NULL COMMENT '药品ID',
    quantity INT NOT NULL COMMENT '数量',
    dosage VARCHAR(50) COMMENT '用法用量',
    amount DECIMAL(10,2) NOT NULL COMMENT '金额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (prescription_id) REFERENCES t_prescription(id),
    FOREIGN KEY (medicine_id) REFERENCES t_medicine(id)
) COMMENT='处方明细表';

CREATE TABLE t_inspection (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '检查ID',
    inspection_no VARCHAR(20) NOT NULL UNIQUE COMMENT '检查单号',
    record_id BIGINT NOT NULL COMMENT '病历ID',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    doctor_id BIGINT NOT NULL COMMENT '开单医生ID',
    inspection_name VARCHAR(100) NOT NULL COMMENT '检查项目名称',
    inspection_fee DECIMAL(10,2) NOT NULL COMMENT '检查费用',
    status TINYINT DEFAULT 1 COMMENT '状态：1未缴费 2已缴费 3检查中 4已完成',
    result TEXT COMMENT '检查结果',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (record_id) REFERENCES t_medical_record(id),
    FOREIGN KEY (patient_id) REFERENCES t_patient(id),
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id)
) COMMENT='检查表';

CREATE TABLE t_test (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '检验ID',
    test_no VARCHAR(20) NOT NULL UNIQUE COMMENT '检验单号',
    record_id BIGINT NOT NULL COMMENT '病历ID',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    doctor_id BIGINT NOT NULL COMMENT '开单医生ID',
    test_name VARCHAR(100) NOT NULL COMMENT '检验项目名称',
    test_fee DECIMAL(10,2) NOT NULL COMMENT '检验费用',
    status TINYINT DEFAULT 1 COMMENT '状态：1未缴费 2已缴费 3检验中 4已完成',
    result TEXT COMMENT '检验结果',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (record_id) REFERENCES t_medical_record(id),
    FOREIGN KEY (patient_id) REFERENCES t_patient(id),
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id)
) COMMENT='检验表';

CREATE TABLE t_treatment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '处置ID',
    treatment_no VARCHAR(20) NOT NULL UNIQUE COMMENT '处置单号',
    record_id BIGINT NOT NULL COMMENT '病历ID',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    doctor_id BIGINT NOT NULL COMMENT '开单医生ID',
    treatment_name VARCHAR(100) NOT NULL COMMENT '处置项目名称',
    treatment_fee DECIMAL(10,2) NOT NULL COMMENT '处置费用',
    status TINYINT DEFAULT 1 COMMENT '状态：1未缴费 2已缴费 3处置中 4已完成',
    result TEXT COMMENT '处置结果',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (record_id) REFERENCES t_medical_record(id),
    FOREIGN KEY (patient_id) REFERENCES t_patient(id),
    FOREIGN KEY (doctor_id) REFERENCES t_doctor(id)
) COMMENT='处置表';

CREATE TABLE t_payment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '缴费ID',
    payment_no VARCHAR(20) NOT NULL UNIQUE COMMENT '缴费单号',
    patient_id BIGINT NOT NULL COMMENT '患者ID',
    total_amount DECIMAL(10,2) NOT NULL COMMENT '总金额',
    paid_amount DECIMAL(10,2) DEFAULT 0.00 COMMENT '实付金额',
    change_amount DECIMAL(10,2) DEFAULT 0.00 COMMENT '找零',
    payment_method VARCHAR(20) COMMENT '支付方式：现金/刷卡/微信/支付宝',
    status TINYINT DEFAULT 1 COMMENT '状态：1未缴费 2已缴费 3已退费',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES t_patient(id)
) COMMENT='缴费表';

CREATE TABLE t_payment_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '缴费明细ID',
    payment_id BIGINT NOT NULL COMMENT '缴费ID',
    item_type VARCHAR(20) NOT NULL COMMENT '项目类型：药品/检查/检验/处置',
    item_id BIGINT NOT NULL COMMENT '项目ID',
    item_name VARCHAR(100) NOT NULL COMMENT '项目名称',
    amount DECIMAL(10,2) NOT NULL COMMENT '金额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (payment_id) REFERENCES t_payment(id)
) COMMENT='缴费明细表';

INSERT INTO t_department (dept_name, dept_code, dept_type, location, phone, description) VALUES
('内科', 'NK', '门诊', '1楼', '010-12345601', '内科门诊'),
('外科', 'WK', '门诊', '1楼', '010-12345602', '外科门诊'),
('儿科', 'EK', '门诊', '2楼', '010-12345603', '儿科门诊'),
('妇科', 'FK', '门诊', '2楼', '010-12345604', '妇科门诊'),
('眼科', 'YK', '门诊', '3楼', '010-12345605', '眼科门诊'),
('耳鼻喉科', 'EBHK', '门诊', '3楼', '010-12345606', '耳鼻喉科门诊'),
('口腔科', 'KQK', '门诊', '3楼', '010-12345607', '口腔科门诊'),
('检验科', 'JYK', '医技', '4楼', '010-12345608', '检验科室'),
('放射科', 'FSK', '医技', '4楼', '010-12345609', '放射科室'),
('超声科', 'CSK', '医技', '4楼', '010-12345610', '超声科室'),
('药房', 'YF', '医技', '1楼', '010-12345611', '药房');

INSERT INTO t_doctor (doctor_no, name, gender, age, phone, dept_id, title, specialty) VALUES
('D001', '张医生', 1, 45, '13800138001', 1, '主任医师', '消化内科'),
('D002', '李医生', 2, 38, '13800138002', 1, '副主任医师', '心血管内科'),
('D003', '王医生', 1, 42, '13800138003', 2, '主任医师', '普通外科'),
('D004', '赵医生', 2, 35, '13800138004', 3, '主治医师', '小儿内科'),
('D005', '刘医生', 1, 40, '13800138005', 4, '副主任医师', '妇科疾病');

INSERT INTO t_medicine (medicine_no, name, specification, unit, price, stock, manufacturer, category) VALUES
('M001', '阿莫西林胶囊', '0.25g*24粒', '盒', 15.00, 500, '某某制药', '抗生素'),
('M002', '布洛芬缓释胶囊', '0.3g*24粒', '盒', 25.00, 300, '某某制药', '解热镇痛'),
('M003', '感冒灵颗粒', '10g*10袋', '盒', 12.00, 800, '某某制药', '感冒药'),
('M004', '维生素C片', '100mg*100片', '瓶', 8.00, 600, '某某制药', '维生素'),
('M005', '奥美拉唑肠溶胶囊', '20mg*14粒', '盒', 35.00, 400, '某某制药', '消化系统'),
('M006', '阿托伐他汀钙片', '10mg*7片', '盒', 45.00, 200, '某某制药', '降脂药'),
('M007', '硝苯地平控释片', '30mg*7片', '盒', 28.00, 300, '某某制药', '降压药'),
('M008', '头孢克肟分散片', '0.1g*6片', '盒', 32.00, 250, '某某制药', '抗生素');

-- 角色表
CREATE TABLE t_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    role_name VARCHAR(50) NOT NULL UNIQUE COMMENT '角色名称',
    role_code VARCHAR(20) NOT NULL UNIQUE COMMENT '角色编码',
    description TEXT COMMENT '角色描述',
    status TINYINT DEFAULT 1 COMMENT '状态：1启用 0停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='角色表';

-- 用户表
CREATE TABLE t_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    name VARCHAR(50) NOT NULL COMMENT '真实姓名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    role_id BIGINT COMMENT '角色ID',
    status TINYINT DEFAULT 1 COMMENT '状态：1启用 0停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES t_role(id)
) COMMENT='用户表';

-- 权限表
CREATE TABLE t_permission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '权限ID',
    permission_name VARCHAR(50) NOT NULL COMMENT '权限名称',
    permission_code VARCHAR(50) NOT NULL UNIQUE COMMENT '权限编码',
    parent_id BIGINT COMMENT '父权限ID',
    type VARCHAR(20) COMMENT '权限类型：menu/button',
    path VARCHAR(100) COMMENT '访问路径',
    icon VARCHAR(50) COMMENT '图标',
    sort INT DEFAULT 0 COMMENT '排序',
    status TINYINT DEFAULT 1 COMMENT '状态：1启用 0停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (parent_id) REFERENCES t_permission(id)
) COMMENT='权限表';

-- 角色权限关联表
CREATE TABLE t_role_permission (
    role_id BIGINT NOT NULL COMMENT '角色ID',
    permission_id BIGINT NOT NULL COMMENT '权限ID',
    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id) REFERENCES t_role(id),
    FOREIGN KEY (permission_id) REFERENCES t_permission(id)
) COMMENT='角色权限关联表';

-- 系统参数表
CREATE TABLE t_system_param (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '参数ID',
    param_key VARCHAR(50) NOT NULL UNIQUE COMMENT '参数键',
    param_value VARCHAR(255) NOT NULL COMMENT '参数值',
    description VARCHAR(200) COMMENT '参数描述',
    status TINYINT DEFAULT 1 COMMENT '状态：1启用 0停用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT='系统参数表';

-- 操作日志表
CREATE TABLE t_operation_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
    type VARCHAR(20) COMMENT '操作类型',
    content TEXT COMMENT '操作内容',
    operator VARCHAR(50) COMMENT '操作人',
    ip VARCHAR(50) COMMENT '操作IP',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间'
) COMMENT='操作日志表';

-- 审计记录表
CREATE TABLE t_audit_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '审计ID',
    module VARCHAR(50) COMMENT '操作模块',
    operation VARCHAR(50) COMMENT '操作类型',
    target_id VARCHAR(50) COMMENT '操作目标ID',
    content TEXT COMMENT '操作内容',
    operator VARCHAR(50) COMMENT '操作人',
    ip VARCHAR(50) COMMENT '操作IP',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间'
) COMMENT='审计记录表';

-- 对话历史表
CREATE TABLE t_chat_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '对话历史ID',
    memory_id VARCHAR(100) NOT NULL COMMENT '会话内存ID',
    user_id VARCHAR(50) COMMENT '用户ID',
    message TEXT NOT NULL COMMENT '消息内容',
    role VARCHAR(20) NOT NULL COMMENT '角色：user/assistant',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_memory_id (memory_id),
    INDEX idx_created_at (created_at)
) COMMENT='对话历史表';

-- 插入初始数据
INSERT INTO t_role (role_name, role_code, description) VALUES
('管理员', 'ADMIN', '系统管理员'),
('医生', 'DOCTOR', '临床医生'),
('护士', 'NURSE', '护理人员'),
('普通用户', 'USER', '普通用户');

INSERT INTO t_user (username, name, password, phone, email, role_id, status) VALUES
('admin', '管理员', 'admin123', '13800138000', 'admin@example.com', 1, 1),
('doctor1', '张医生', 'doctor123', '13800138001', 'doctor1@example.com', 2, 1),
('nurse1', '李护士', 'nurse123', '13800138002', 'nurse1@example.com', 3, 1);

INSERT INTO t_permission (permission_name, permission_code, parent_id, type, path, icon, sort) VALUES
('系统管理', 'system:manage', NULL, 'menu', '/system', 'Setting', 1),
('用户管理', 'user:manage', 1, 'menu', '/system/user', 'User', 1),
('用户列表', 'user:list', 2, 'button', '', '', 1),
('添加用户', 'user:add', 2, 'button', '', '', 2),
('编辑用户', 'user:edit', 2, 'button', '', '', 3),
('删除用户', 'user:delete', 2, 'button', '', '', 4),
('角色管理', 'role:manage', 1, 'menu', '/system/role', 'UserFilled', 2),
('角色列表', 'role:list', 7, 'button', '', '', 1),
('添加角色', 'role:add', 7, 'button', '', '', 2),
('编辑角色', 'role:edit', 7, 'button', '', '', 3),
('删除角色', 'role:delete', 7, 'button', '', '', 4),
('权限管理', 'permission:manage', 1, 'menu', '/system/permission', 'Lock', 3),
('权限列表', 'permission:list', 12, 'button', '', '', 1),
('添加权限', 'permission:add', 12, 'button', '', '', 2),
('编辑权限', 'permission:edit', 12, 'button', '', '', 3),
('删除权限', 'permission:delete', 12, 'button', '', '', 4),
('系统参数', 'system:params', 1, 'menu', '/system/params', 'Collection', 4),
('日志管理', 'system:log', 1, 'menu', '/system/log', 'Document', 5);

INSERT INTO t_role_permission (role_id, permission_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6),
(1, 7), (1, 8), (1, 9), (1, 10), (1, 11),
(1, 12), (1, 13), (1, 14), (1, 15), (1, 16),
(1, 17), (1, 18),
(2, 1), (2, 2), (2, 3),
(3, 1), (3, 2), (3, 3);

INSERT INTO t_system_param (param_key, param_value, description) VALUES
('systemName', '医院门诊管理系统', '系统名称'),
('systemVersion', '1.0.0', '系统版本'),
('pageSize', '10', '默认分页大小'),
('captchaExpiry', '900', '验证码有效期（秒）'),
('tokenExpiry', '86400', 'Token有效期（秒）');
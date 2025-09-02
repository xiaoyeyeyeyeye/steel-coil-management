-- ================================================
-- Flyway Migration: V1__init_schema_with_data.sql
-- 初始化数据库表结构与基础数据
-- ================================================

-- =======================
-- 1. 用户与角色管理
-- =======================
CREATE TABLE role (
    role_id BIGSERIAL PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE NOT NULL,
    description VARCHAR(200)
);

CREATE TABLE "user" (
    user_id BIGSERIAL PRIMARY KEY,
    job_number VARCHAR(50) UNIQUE NOT NULL,
    phone_number VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(128) NOT NULL,
    name VARCHAR(50) UNIQUE NOT NULL,
    role_id BIGINT REFERENCES role(role_id) ON DELETE RESTRICT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =======================
-- 2. 厂家信息表
-- =======================
CREATE TABLE manufacturers (
    manufacturer_id BIGSERIAL PRIMARY KEY,
    manufacturer_name VARCHAR(50),
    manufacturer_description VARCHAR(255)
);

-- =======================
-- 3. 位置表
-- =======================
CREATE TABLE location (
    location_id BIGSERIAL PRIMARY KEY,
    zone_name VARCHAR(50),
    x_coord FLOAT,
    y_coord FLOAT,
    z_coord FLOAT,
    x_number INT,
    y_number INT,
    z_number INT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =======================
-- 4. 钢卷信息表
-- =======================
CREATE TYPE coil_status AS ENUM ('在库','已出库','废弃');

CREATE TABLE steel_coil (
    coil_id BIGSERIAL PRIMARY KEY,
    coil_no VARCHAR(50) UNIQUE NOT NULL,
    coil_name VARCHAR(100),
    coil_grade VARCHAR(100),
    coil_size VARCHAR(100),
    product_standard VARCHAR(100),
    sheet VARCHAR(100),
    length VARCHAR(100),
    heat_no VARCHAR(100),
    coil_class VARCHAR(100),
    weight_t DECIMAL(10,2),
    weight_kg DECIMAL(10,5),
    contract_no VARCHAR(100),
    destination VARCHAR(100),
    date_production TIMESTAMP,
    consumer VARCHAR(100),
    manufacturer_id BIGINT REFERENCES manufacturers(manufacturer_id) ON DELETE SET NULL,
    status coil_status,
    location_id BIGINT REFERENCES location(location_id) ON DELETE SET NULL,
    entry_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    out_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    remark VARCHAR(255)
);

-- =======================
-- 5. 钢卷位置更新日志
-- =======================
CREATE TYPE update_source AS ENUM ('MANUAL','CAMERA','GPS');

CREATE TABLE position_update_log (
    log_id BIGSERIAL PRIMARY KEY,
    coil_id BIGINT REFERENCES steel_coil(coil_id) ON DELETE CASCADE,
    old_location BIGINT REFERENCES location(location_id) ON DELETE SET NULL,
    new_location BIGINT REFERENCES location(location_id) ON DELETE SET NULL,
    update_source update_source NOT NULL,
    updated_by BIGINT REFERENCES "user"(user_id) ON DELETE SET NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_position_update_coil_time ON position_update_log (coil_id, updated_at DESC);

-- =======================
-- 6. 出入库操作表
-- =======================
CREATE TYPE operation_type AS ENUM ('IN','OUT');

CREATE TABLE inventory_operation (
    operation_id BIGSERIAL PRIMARY KEY,
    coil_id BIGINT REFERENCES steel_coil(coil_id) ON DELETE CASCADE,
    operation_type operation_type NOT NULL,
    operator_id BIGINT REFERENCES "user"(user_id) ON DELETE SET NULL,
    operation_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    remarks VARCHAR(200)
);

CREATE INDEX idx_inventory_operation_coil_time ON inventory_operation (coil_id, operation_time DESC);

-- =======================
-- 7. 二维码补打日志
-- =======================
CREATE TABLE qr_code_print_log (
    print_id BIGSERIAL PRIMARY KEY,
    coil_id BIGINT REFERENCES steel_coil(coil_id) ON DELETE CASCADE,
    operator_id BIGINT REFERENCES "user"(user_id) ON DELETE SET NULL,
    print_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reason VARCHAR(200)
);

-- =======================
-- 8. 系统操作日志
-- =======================
CREATE TABLE action_log (
    log_id BIGSERIAL PRIMARY KEY,
    operator_id BIGINT REFERENCES "user"(user_id) ON DELETE SET NULL,
    action_type VARCHAR(50) NOT NULL,
    action_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    details TEXT
);

CREATE INDEX idx_action_log_type ON action_log (action_type);

-- =======================
-- 9. 告警信息表
-- =======================
CREATE TYPE alarm_status AS ENUM ('未处理','忽略','已解决');

CREATE TABLE alarm (
    alarm_id BIGSERIAL PRIMARY KEY,
    coil_id BIGINT REFERENCES steel_coil(coil_id) ON DELETE CASCADE,
    message VARCHAR(200) NOT NULL,
    alarm_type VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    manual_result alarm_status NOT NULL
);

-- =======================
-- 10. 位置信息对应表
-- =======================
CREATE TYPE contrast_result AS ENUM ('匹配','不匹配');

CREATE TABLE location_contrast (
    contrast_id BIGSERIAL PRIMARY KEY,
    coil_id BIGINT REFERENCES steel_coil(coil_id) ON DELETE CASCADE,
    location_id BIGINT REFERENCES location(location_id) ON DELETE CASCADE,
    status coil_status,
    contrast_result contrast_result NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =======================
-- 11. 视图: 当前库存
-- =======================
CREATE VIEW view_current_inventory AS
SELECT
    c.coil_id,
    c.coil_no,
    c.coil_name AS spec,
    c.weight_t AS weight,
    l.zone_name,
    l.x_coord, l.y_coord, l.z_coord
FROM steel_coil c
JOIN location l ON c.location_id = l.location_id
WHERE c.status='在库';

-- =======================
-- 12. 初始化基础数据
-- =======================

-- 12.1 角色
INSERT INTO role (role_name, description) VALUES
('admin', '管理员，拥有全部权限'),
('user', '普通用户，操作受限'),
('device', '设备账号，用于硬件接口');

-- 12.2 默认用户（密码示例：AES加密后的字符串，可用Spring Security BCrypt替换）
INSERT INTO "user" (job_number, phone_number, password, name, role_id)
VALUES
('admin001', '18800000001', 'admin_password_encrypted', '管理员', 1),
('user001', '18800000002', 'user_password_encrypted', '普通用户1', 2),
('device001', '18800000003', 'device_password_encrypted', '设备1', 3);

-- 12.3 厂家
INSERT INTO manufacturers (manufacturer_name, manufacturer_description)
VALUES
('钢铁厂A', '主供应商'),
('钢铁厂B', '备用供应商');

-- 12.4 仓库位置
INSERT INTO location (zone_name, x_coord, y_coord, z_coord, x_number, y_number, z_number)
VALUES
('库区1', 0,0,0, 1,1,1),
('库区1', 5,0,0, 2,1,1),
('库区2', 0,5,0, 1,2,1);

-- 12.5 示例钢卷
INSERT INTO steel_coil (coil_no, coil_name, coil_grade, coil_size, product_standard, weight_t, weight_kg, manufacturer_id, status, location_id)
VALUES
('C001', '热轧卷1', 'HRB400', '2.0x1000', 'GB/T123', 10.5, 10500, 1, '在库', 1),
('C002', '热轧卷2', 'HRB400', '2.5x1200', 'GB/T123', 12.0, 12000, 2, '在库', 2),
('C003', '热轧卷3', 'HRB500', '3.0x1500', 'GB/T456', 15.0, 15000, 1, '在库', 3);


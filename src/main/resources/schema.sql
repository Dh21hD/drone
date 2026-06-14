/**
 * 【数据库初始化脚本】无人机管理系统数据库表结构定义
 * 
 * 文件职责：
 * 1. 定义无人机数据表结构
 * 2. 应用启动时自动执行（由DataSourceInitConfig配置）
 * 
 * 表结构说明：
 * 表名: drones（无人机表）
 * 
 * 字段说明：
 * - id: 主键，自增整数
 * - name: 无人机名称，必填，最大100字符
 * - model: 无人机型号，必填，最大50字符
 * - manufacturer: 制造商，必填，最大100字符
 * - weight: 重量，必填，浮点型（单位：kg）
 * - max_altitude: 最大飞行高度，必填，整数（单位：米）
 * - max_flight_time: 最大飞行时间，必填，整数（单位：分钟）
 * - description: 描述信息，可选，最大500字符
 * - status: 状态，默认'active'，最大20字符
 *   状态值说明：
 *   - active: 正常
 *   - inactive: 停用
 *   - maintenance: 维护中
 *   - deployed: 已部署
 * - created_at: 创建时间，必填，字符串格式（如：yyyy-MM-dd HH:mm:ss）
 * - updated_at: 更新时间，必填，字符串格式（如：yyyy-MM-dd HH:mm:ss）
 * 
 * 使用方式：
 * 应用启动时，Spring Boot会自动执行此脚本初始化数据库表
 */

-- 创建无人机表（如果不存在）
CREATE TABLE IF NOT EXISTS drones (
    id INTEGER PRIMARY KEY AUTOINCREMENT,           -- 主键ID，自增
    name VARCHAR(100) NOT NULL,                    -- 无人机名称
    model VARCHAR(50) NOT NULL,                    -- 无人机型号
    manufacturer VARCHAR(100) NOT NULL,            -- 制造商
    weight DOUBLE NOT NULL,                        -- 重量(kg)
    max_altitude INTEGER NOT NULL,                 -- 最大飞行高度(m)
    max_flight_time INTEGER NOT NULL,              -- 最大飞行时间(min)
    description VARCHAR(500),                      -- 描述信息
    status VARCHAR(20) DEFAULT 'active',           -- 状态，默认正常
    created_at VARCHAR(20) NOT NULL,               -- 创建时间
    updated_at VARCHAR(20) NOT NULL                -- 更新时间
);

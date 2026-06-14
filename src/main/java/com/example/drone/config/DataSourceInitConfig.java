/**
 * 【配置层 - Config】数据库初始化配置类
 * 
 * 工作层：配置层 (Configuration Layer)
 * 职责：确保SQLite数据库表在应用启动时被正确创建。
 * 
 * 实现方式：实现 CommandLineRunner 接口，在应用启动时执行初始化逻辑。
 * 
 * 初始化内容：
 * - 创建 drones 表（如果不存在）
 * - 设置表的字段结构和约束
 * 
 * 适用场景：SQLite 嵌入式数据库，首次启动时自动建表。
 */
package com.example.drone.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

/**
 * 数据库表初始化器
 * 在应用启动时执行SQL脚本创建表
 */
@Component
public class DataSourceInitConfig implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    /**
     * 应用启动时执行数据库初始化
     */
    @Override
    public void run(String... args) throws Exception {
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            
            String createTableSQL = 
                "CREATE TABLE IF NOT EXISTS drones (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name VARCHAR(100) NOT NULL," +
                "model VARCHAR(50) NOT NULL," +
                "manufacturer VARCHAR(100) NOT NULL," +
                "weight DOUBLE NOT NULL," +
                "max_altitude INTEGER NOT NULL," +
                "max_flight_time INTEGER NOT NULL," +
                "description VARCHAR(500)," +
                "status VARCHAR(20) DEFAULT 'active'," +
                "created_at VARCHAR(20) NOT NULL," +
                "updated_at VARCHAR(20) NOT NULL" +
                ")";
            
            
            statement.execute(createTableSQL);
            System.out.println("Database table 'drones' initialized successfully");
        } catch (Exception e) {
            System.err.println("Error initializing database table: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
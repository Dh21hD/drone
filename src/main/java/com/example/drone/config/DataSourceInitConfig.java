/**
 * 【配置类】数据库初始化配置
 * 
 * 在应用启动时自动创建数据库表
 */
package com.example.drone.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Component
public class DataSourceInitConfig implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            
            // 创建无人机表
            statement.execute(
                "CREATE TABLE IF NOT EXISTS drones (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name VARCHAR(100) NOT NULL, " +
                "model VARCHAR(50) NOT NULL, " +
                "manufacturer VARCHAR(100) NOT NULL, " +
                "weight DOUBLE NOT NULL, " +
                "max_altitude INTEGER NOT NULL, " +
                "max_flight_time INTEGER NOT NULL, " +
                "description VARCHAR(500), " +
                "status VARCHAR(20) DEFAULT 'active', " +
                "created_at VARCHAR(20) NOT NULL, " +
                "updated_at VARCHAR(20) NOT NULL)"
            );
            
            System.out.println("数据库表初始化完成");
        } catch (Exception e) {
            System.out.println("数据库初始化失败: " + e.getMessage());
        }
    }
}
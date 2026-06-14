/**
 * 【启动类】无人机管理系统 - Spring Boot 启动入口
 * 
 * 前后端不分离版本：
 * - 使用 Thymeleaf 模板引擎渲染页面
 * - 后端直接返回 HTML 视图
 */
package com.example.drone;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.drone.mapper")
public class DroneApplication {
    public static void main(String[] args) {
        SpringApplication.run(DroneApplication.class, args);
    }
}
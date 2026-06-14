/**
 * 【启动层 - Bootstrap】无人机信息管理系统 - Spring Boot 启动类
 * 
 * 工作层：启动层 (Bootstrap Layer)
 * 职责：作为整个应用的入口点，负责启动 Spring Boot 应用程序。
 * 
 * 使用 @SpringBootApplication 注解启用自动配置、组件扫描和配置属性绑定。
 * 使用 @MapperScan 注解扫描 MyBatis Mapper 接口所在的包。
 * 
 * 项目分层结构：
 * ├── controller/     # 控制层：处理HTTP请求
 * ├── service/        # 服务层：业务逻辑处理
 * ├── mapper/         # 数据访问层：数据库操作
 * ├── entity/         # 实体层：数据库实体映射
 * ├── dto/            # 数据传输层：请求/响应数据封装
 * ├── config/         # 配置层：应用配置
 * └── interceptor/    # 拦截器层：请求拦截处理
 */
package com.example.drone;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 无人机管理系统启动类
 */
@SpringBootApplication
@MapperScan("com.example.drone.mapper")
public class DroneApplication {

    /**
     * 应用程序主入口方法
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(DroneApplication.class, args);
    }
}
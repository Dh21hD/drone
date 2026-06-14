/**
 * 【配置层 - Config】Web MVC 配置类
 * 
 * 工作层：配置层 (Configuration Layer)
 * 职责：配置 Spring MVC 相关的自定义设置。
 * 
 * 配置内容：
 * - 注册自定义拦截器（如 RequestLoggingInterceptor）
 * - 配置跨域访问（CORS）
 * - 配置视图解析器
 * - 配置静态资源访问
 * 
 * 实现方式：实现 WebMvcConfigurer 接口，重写相关方法进行扩展配置。
 */
package com.example.drone.config;

import com.example.drone.interceptor.RequestLoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置类
 * 实现 WebMvcConfigurer 接口以扩展 Spring MVC 功能
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 注册拦截器
     * 
     * 将自定义的请求日志拦截器注册到 Spring MVC 中，
     * 并指定拦截路径为所有 API 请求（/api/**）
     * 
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RequestLoggingInterceptor())
                .addPathPatterns("/api/**");
    }

    /**
     * 配置跨域访问
     * 
     * 允许前端Vue应用（运行在http://localhost:5173、5174或5175）访问后端API
     * 
     * @param registry 跨域注册器
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173", "http://localhost:5174", "http://localhost:5175")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
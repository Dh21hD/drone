/**
 * 【配置层 - Config】Apache Shiro 安全框架配置类
 * 
 * 工作层：配置层 (Configuration Layer)
 * 职责：配置 Shiro 的安全管理相关设置。
 * 
 * 配置内容：
 * - Realm 配置（认证和授权数据源）
 * - 过滤器链配置（URL 访问控制规则）
 * - 会话管理配置
 * - 密码加密配置
 * 
 * 当前配置说明：
 * - 使用简单的文本配置 Realm（演示用途）
 * - 配置了 URL 过滤器链规则
 * - 实际生产环境应使用数据库 Realm
 */
package com.example.drone.config;

import org.apache.shiro.realm.Realm;
import org.apache.shiro.realm.text.TextConfigurationRealm;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.spring.web.config.ShiroFilterChainDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Shiro 安全配置类
 * 配置认证、授权和过滤器链规则
 */
@Configuration
public class ShiroConfig {

    /**
     * 配置 Realm
     * 
     * 使用 TextConfigurationRealm 作为简单的认证数据源，
     * 定义了两个用户：admin 和 user，
     * admin 拥有 admin 角色，user 拥有 user 角色。
     * 
     * @return Realm 实例
     */
    @Bean
    public Realm realm() {
        TextConfigurationRealm realm = new TextConfigurationRealm();
        // 定义用户：用户名 = 密码, 角色
        realm.setUserDefinitions("admin = admin, admin\n" +
                "user = user, user");
        // 定义角色权限
        realm.setRoleDefinitions("admin = *\n" +
                "user = read");
        return realm;
    }

    /**
     * 配置过滤器链
     * 
     * 定义 URL 访问规则：
     * - /api/**：匿名访问（无需登录）
     * - /**：匿名访问（无需登录）
     * 
     * @return ShiroFilterChainDefinition 实例
     */
    @Bean
    public ShiroFilterChainDefinition shiroFilterChainDefinition() {
        DefaultShiroFilterChainDefinition chainDefinition = new DefaultShiroFilterChainDefinition();
        // 设置所有 API 请求允许匿名访问
        chainDefinition.addPathDefinition("/api/**", "anon");
        // 设置其他请求允许匿名访问
        chainDefinition.addPathDefinition("/**", "anon");
        return chainDefinition;
    }
}
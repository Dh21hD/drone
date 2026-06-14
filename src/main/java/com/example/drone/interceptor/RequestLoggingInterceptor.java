/**
 * 【拦截器层 - Interceptor】请求日志拦截器
 * 
 * 工作层：拦截器层 (Interceptor Layer)
 * 职责：在请求处理的各个阶段进行拦截，记录请求日志信息。
 * 
 * 记录的信息包括：
 * - 请求方法（GET、POST、PUT、DELETE等）
 * - 请求URL和URI
 * - 请求参数
 * - 请求来源IP和端口
 * - 请求头信息
 * - 响应状态码
 * - 请求处理异常信息
 * 
 * 拦截时机：
 * - preHandle()     请求处理前执行
 * - postHandle()    请求处理后、视图渲染前执行
 * - afterCompletion() 请求完全完成后执行
 * 
 * 应用场景：调试、日志审计、性能监控
 */
package com.example.drone.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Enumeration;

/**
 * 请求日志拦截器
 * 实现 HandlerInterceptor 接口，在请求处理的各个阶段记录日志
 */
public class RequestLoggingInterceptor implements HandlerInterceptor {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    /**
     * 请求处理前执行
     * 
     * 记录请求的基本信息，包括：
     * - 请求方法、URL、URI
     * - 请求参数、来源IP、端口
     * - User-Agent 和所有请求头信息
     * 
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param handler 处理器对象
     * @return true 表示继续执行后续拦截器和处理器
     * @throws Exception 异常时抛出
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        logger.info("===========================================");
        logger.info("请求开始");
        logger.info("请求方法: {}", request.getMethod());
        logger.info("请求URL: {}", request.getRequestURL());
        logger.info("请求URI: {}", request.getRequestURI());
        logger.info("请求参数: {}", request.getQueryString());
        logger.info("请求来源IP: {}", request.getRemoteAddr());
        logger.info("请求Host: {}", request.getRemoteHost());
        logger.info("请求端口: {}", request.getRemotePort());
        logger.info("User-Agent: {}", request.getHeader("User-Agent"));
        
        // 遍历并记录所有请求头
        logger.info("请求头信息:");
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            logger.info("  {}: {}", headerName, request.getHeader(headerName));
        }
        
        logger.info("===========================================");
        return true;
    }

    /**
     * 请求处理后、视图渲染前执行
     * 
     * 记录响应状态码和Content-Type
     * 
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param handler 处理器对象
     * @param modelAndView 模型视图对象
     * @throws Exception 异常时抛出
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        logger.info("===========================================");
        logger.info("请求处理完成");
        logger.info("响应状态码: {}", response.getStatus());
        logger.info("响应Content-Type: {}", response.getContentType());
        logger.info("===========================================");
    }

    /**
     * 请求完全完成后执行
     * 
     * 如果请求过程中发生异常，记录异常信息
     * 
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param handler 处理器对象
     * @param ex 异常对象（如果有）
     * @throws Exception 异常时抛出
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 如果有异常，记录错误日志
        if (ex != null) {
            logger.error("请求处理异常: {}", ex.getMessage(), ex);
        }
        logger.info("===========================================");
        logger.info("请求结束");
        logger.info("===========================================");
    }
}
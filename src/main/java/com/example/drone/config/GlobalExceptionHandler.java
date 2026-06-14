/**
 * 【配置层 - Config】全局异常处理器
 * 
 * 工作层：配置层 (Configuration Layer)
 * 职责：统一处理应用中的异常，返回统一格式的错误响应，并记录详细的错误日志。
 * 
 * 处理的异常类型：
 * - Exception                          通用异常
 * - MethodArgumentNotValidException     参数验证异常（@Valid 校验失败）
 * - ConstraintViolationException        约束违反异常
 * 
 * 响应格式：统一使用 ResponseDTO 封装错误信息
 * 
 * 实现方式：使用 @RestControllerAdvice 注解，通过 @ExceptionHandler 方法处理不同类型异常。
 */
package com.example.drone.config;

import com.example.drone.dto.ResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.stream.Collectors;

/**
 * 全局异常处理类
 * 捕获并处理所有控制器抛出的异常
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理所有未捕获的异常
     *
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDTO<Void>> handleException(Exception ex) {
        logger.error("服务器内部错误", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseDTO.error(500, "服务器内部错误: " + ex.getMessage()));
    }

    /**
     * 处理非法参数异常
     *
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResponseDTO<Void>> handleIllegalArgumentException(IllegalArgumentException ex) {
        logger.warn("参数错误: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ResponseDTO.error(400, "参数错误: " + ex.getMessage()));
    }

    /**
     * 处理参数校验异常（@Valid注解）
     *
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO<Void>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        logger.warn("参数校验失败: {}", errorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ResponseDTO.error(400, "参数校验失败: " + errorMessage));
    }

    /**
     * 处理约束校验异常（@Validated注解）
     *
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseDTO<Void>> handleConstraintViolationException(ConstraintViolationException ex) {
        String errorMessage = ex.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining(", "));
        logger.warn("参数校验失败: {}", errorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ResponseDTO.error(400, "参数校验失败: " + errorMessage));
    }
}
/**
 * 【数据传输层 - DTO】统一响应数据传输对象
 * 
 * 工作层：数据传输层 (Data Transfer Object Layer)
 * 职责：封装所有 API 响应，提供统一的数据格式，便于前端统一处理。
 * 
 * 统一响应格式：
 * {
 *   "code": 状态码,
 *   "message": "提示信息",
 *   "data": 响应数据
 * }
 * 
 * 状态码说明：
 * - 200: 成功
 * - 400: 请求参数错误
 * - 404: 资源不存在
 * - 500: 服务器内部错误
 * 
 * 提供的静态方法：
 * - success(T data)              成功响应（带数据）
 * - success(String message, T data) 成功响应（带消息和数据）
 * - error(int code, String message) 错误响应
 */
package com.example.drone.dto;

/**
 * 统一响应封装类
 * @param <T> 响应数据类型
 */
public class ResponseDTO<T> {

    /**
     * 状态码
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 默认构造函数
     */
    public ResponseDTO() {
    }

    /**
     * 全参构造函数
     * 
     * @param code 状态码
     * @param message 提示信息
     * @param data 响应数据
     */
    public ResponseDTO(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 成功响应（带数据）
     * 
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> ResponseDTO<T> success(T data) {
        return new ResponseDTO<T>(200, "success", data);
    }

    /**
     * 成功响应（带消息和数据）
     * 
     * @param message 提示信息
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> ResponseDTO<T> success(String message, T data) {
        return new ResponseDTO<T>(200, message, data);
    }

    /**
     * 错误响应（带状态码和消息）
     * 
     * @param code 状态码
     * @param message 错误信息
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> ResponseDTO<T> error(Integer code, String message) {
        return new ResponseDTO<T>(code, message, null);
    }

    /**
     * 错误响应（默认500状态码）
     * 
     * @param message 错误信息
     * @param <T> 数据类型
     * @return 响应对象
     */
    public static <T> ResponseDTO<T> error(String message) {
        return new ResponseDTO<T>(500, message, null);
    }

    // Getters and Setters

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
/**
 * 【数据传输层 - DTO】无人机数据传输对象
 * 
 * 工作层：数据传输层 (Data Transfer Object Layer)
 * 职责：用于在客户端和服务端之间传输无人机数据，隔离实体层与外部接口。
 * 
 * 与实体类的区别：
 * - 不包含数据库相关字段（如createdAt, updatedAt）
 * - 主要用于新增和更新操作的请求体
 * - 进行数据验证注解标注
 * 
 * 使用场景：
 * - POST /api/drones    创建无人机时的请求体
 * - PUT /api/drones/{id} 更新无人机时的请求体
 */
package com.example.drone.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 无人机数据传输对象
 * 用于请求和响应中的数据传输
 */
public class DroneDTO {

    /**
     * 无人机ID（更新时使用）
     */
    private Long id;

    /**
     * 无人机名称（必填，最大100字符）
     */
    @NotBlank(message = "无人机名称不能为空")
    @Size(max = 100, message = "无人机名称长度不能超过100个字符")
    private String name;

    /**
     * 无人机型号（必填，最大50字符）
     */
    @NotBlank(message = "型号不能为空")
    @Size(max = 50, message = "型号长度不能超过50个字符")
    private String model;

    /**
     * 制造商名称（必填，最大100字符）
     */
    @NotBlank(message = "制造商不能为空")
    @Size(max = 100, message = "制造商长度不能超过100个字符")
    private String manufacturer;

    /**
     * 无人机重量（kg，必填）
     */
    @NotNull(message = "重量不能为空")
    private Double weight;

    /**
     * 最大飞行高度（米，必填）
     */
    @NotNull(message = "最大飞行高度不能为空")
    private Integer maxAltitude;

    /**
     * 最大飞行时间（分钟，必填）
     */
    @NotNull(message = "最大飞行时间不能为空")
    private Integer maxFlightTime;

    /**
     * 描述信息（最大500字符）
     */
    @Size(max = 500, message = "描述长度不能超过500个字符")
    private String description;

    /**
     * 状态（active/inactive/maintenance/deployed，最大20字符）
     */
    @Size(max = 20, message = "状态长度不能超过20个字符")
    private String status;

    /**
     * 默认构造函数
     */
    public DroneDTO() {
    }

    /**
     * 全参构造函数
     * 
     * @param id 无人机ID
     * @param name 名称
     * @param model 型号
     * @param manufacturer 制造商
     * @param weight 重量
     * @param maxAltitude 最大飞行高度
     * @param maxFlightTime 最大飞行时间
     * @param description 描述
     * @param status 状态
     */
    public DroneDTO(Long id, String name, String model, String manufacturer, Double weight, Integer maxAltitude,
                    Integer maxFlightTime, String description, String status) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.manufacturer = manufacturer;
        this.weight = weight;
        this.maxAltitude = maxAltitude;
        this.maxFlightTime = maxFlightTime;
        this.description = description;
        this.status = status;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Integer getMaxAltitude() {
        return maxAltitude;
    }

    public void setMaxAltitude(Integer maxAltitude) {
        this.maxAltitude = maxAltitude;
    }

    public Integer getMaxFlightTime() {
        return maxFlightTime;
    }

    public void setMaxFlightTime(Integer maxFlightTime) {
        this.maxFlightTime = maxFlightTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
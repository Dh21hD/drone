/**
 * 【实体类】无人机实体
 * 
 * 对应数据库表：drones
 * 用于存储无人机的基本信息
 */
package com.example.drone.entity;

public class Drone {
    private Long id;              // 主键ID
    private String name;          // 名称
    private String model;         // 型号
    private String manufacturer;  // 制造商
    private Double weight;        // 重量(kg)
    private Integer maxAltitude;  // 最大飞行高度(m)
    private Integer maxFlightTime;// 最大飞行时间(min)
    private String description;   // 描述
    private String status;        // 状态
    private String createdAt;     // 创建时间
    private String updatedAt;     // 更新时间

    public Drone() {}

    public Drone(Long id, String name, String model, String manufacturer, Double weight,
                 Integer maxAltitude, Integer maxFlightTime, String description,
                 String status, String createdAt, String updatedAt) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.manufacturer = manufacturer;
        this.weight = weight;
        this.maxAltitude = maxAltitude;
        this.maxFlightTime = maxFlightTime;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getter and Setter methods
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public Integer getMaxAltitude() { return maxAltitude; }
    public void setMaxAltitude(Integer maxAltitude) { this.maxAltitude = maxAltitude; }
    public Integer getMaxFlightTime() { return maxFlightTime; }
    public void setMaxFlightTime(Integer maxFlightTime) { this.maxFlightTime = maxFlightTime; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
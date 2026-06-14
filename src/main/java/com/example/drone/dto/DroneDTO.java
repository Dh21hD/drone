/**
 * 【数据传输对象】无人机DTO
 * 
 * 用于接收前端表单提交的数据
 * 与实体类分离，便于数据验证和转换
 */
package com.example.drone.dto;

public class DroneDTO {
    private String name;
    private String model;
    private String manufacturer;
    private Double weight;
    private Integer maxAltitude;
    private Integer maxFlightTime;
    private String description;
    private String status;

    public DroneDTO() {}

    // Getter and Setter methods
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
}
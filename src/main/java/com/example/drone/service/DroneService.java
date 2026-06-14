/**
 * 【Service接口】无人机服务层
 * 
 * 定义业务逻辑方法
 */
package com.example.drone.service;

import com.example.drone.dto.DroneDTO;
import com.example.drone.entity.Drone;
import java.util.List;

public interface DroneService {
    List<Drone> getAllDrones();
    Drone getDroneById(Long id);
    List<Drone> searchDronesByName(String name);
    Drone createDrone(DroneDTO droneDTO);
    Drone updateDrone(Long id, DroneDTO droneDTO);
    void deleteDrone(Long id);
    Drone generateDroneByAI();
}
/**
 * 【Service实现类】无人机服务层实现
 * 
 * 实现具体的业务逻辑
 */
package com.example.drone.service.impl;

import com.example.drone.dto.DroneDTO;
import com.example.drone.entity.Drone;
import com.example.drone.mapper.DroneMapper;
import com.example.drone.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;

@Service
public class DroneServiceImpl implements DroneService {

    @Autowired
    private DroneMapper droneMapper;

    // AI生成用的预设数据
    private static final String[] MANUFACTURERS = {"大疆创新", "亿航智能", "极飞科技", "昊翔", "零度智控", "Parrot", "DJI", "Autel"};
    private static final String[] MODELS = {"Mavic Pro", "Phantom 4", "Inspire 2", "Spark", "Mini 2", "Air 2S", "FPV", "Matrice 300"};
    private static final String[] STATUS = {"active", "inactive", "maintenance", "deployed"};
    private static final String[] DESCRIPTIONS = {
        "高性能航拍无人机，支持4K高清摄像",
        "便携折叠设计，适合户外旅行",
        "专业级无人机，适用于测绘和巡检",
        "入门级无人机，易于操作",
        "长续航无人机，飞行时间超过30分钟",
        "避障功能强大，适合复杂环境"
    };

    @Override
    public List<Drone> getAllDrones() {
        return droneMapper.findAll();
    }

    @Override
    public Drone getDroneById(Long id) {
        return droneMapper.findById(id);
    }

    @Override
    public List<Drone> searchDronesByName(String name) {
        return droneMapper.findByName(name);
    }

    @Override
    @Transactional
    public Drone createDrone(DroneDTO droneDTO) {
        Drone drone = convertToEntity(droneDTO);
        String now = getCurrentTime();
        drone.setCreatedAt(now);
        drone.setUpdatedAt(now);
        if (drone.getStatus() == null) {
            drone.setStatus("active");
        }
        droneMapper.insert(drone);
        return drone;
    }

    @Override
    @Transactional
    public Drone updateDrone(Long id, DroneDTO droneDTO) {
        Drone existingDrone = droneMapper.findById(id);
        if (existingDrone == null) {
            return null;
        }
        updateEntityFromDTO(existingDrone, droneDTO);
        existingDrone.setUpdatedAt(getCurrentTime());
        droneMapper.update(existingDrone);
        return existingDrone;
    }

    @Override
    @Transactional
    public void deleteDrone(Long id) {
        droneMapper.deleteById(id);
    }

    @Override
    @Transactional
    public Drone generateDroneByAI() {
        Random random = new Random();
        DroneDTO dto = new DroneDTO();
        
        dto.setName("AI-Generated Drone " + System.currentTimeMillis());
        dto.setModel(MODELS[random.nextInt(MODELS.length)]);
        dto.setManufacturer(MANUFACTURERS[random.nextInt(MANUFACTURERS.length)]);
        dto.setWeight(Math.round((1.0 + random.nextDouble() * 5.0) * 100.0) / 100.0);
        dto.setMaxAltitude(100 + random.nextInt(4900));
        dto.setMaxFlightTime(15 + random.nextInt(45));
        dto.setDescription(DESCRIPTIONS[random.nextInt(DESCRIPTIONS.length)]);
        dto.setStatus(STATUS[random.nextInt(STATUS.length)]);
        
        return createDrone(dto);
    }

    private Drone convertToEntity(DroneDTO dto) {
        Drone drone = new Drone();
        drone.setName(dto.getName());
        drone.setModel(dto.getModel());
        drone.setManufacturer(dto.getManufacturer());
        drone.setWeight(dto.getWeight());
        drone.setMaxAltitude(dto.getMaxAltitude());
        drone.setMaxFlightTime(dto.getMaxFlightTime());
        drone.setDescription(dto.getDescription());
        drone.setStatus(dto.getStatus());
        return drone;
    }

    private void updateEntityFromDTO(Drone drone, DroneDTO dto) {
        if (dto.getName() != null) drone.setName(dto.getName());
        if (dto.getModel() != null) drone.setModel(dto.getModel());
        if (dto.getManufacturer() != null) drone.setManufacturer(dto.getManufacturer());
        if (dto.getWeight() != null) drone.setWeight(dto.getWeight());
        if (dto.getMaxAltitude() != null) drone.setMaxAltitude(dto.getMaxAltitude());
        if (dto.getMaxFlightTime() != null) drone.setMaxFlightTime(dto.getMaxFlightTime());
        if (dto.getDescription() != null) drone.setDescription(dto.getDescription());
        if (dto.getStatus() != null) drone.setStatus(dto.getStatus());
    }

    private String getCurrentTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
}
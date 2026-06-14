/**
 * 【服务层 - Service】无人机服务层实现类
 * 
 * 工作层：服务层 (Service Layer)
 * 职责：实现 DroneService 接口，提供无人机管理的具体业务逻辑实现。
 * 
 * 实现内容包括：
 * - CRUD 操作的具体实现
 * - AI自动生成无人机属性的算法实现
 * - DTO 到 Entity 的转换逻辑
 * - 事务管理与数据验证
 * 
 * 依赖：DroneMapper (数据访问层)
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

/**
 * 无人机服务实现类
 * 提供无人机管理业务逻辑的具体实现
 */
@Service
public class DroneServiceImpl implements DroneService {

    /**
     * 无人机数据访问层接口注入
     */
    @Autowired
    private DroneMapper droneMapper;

    /**
     * AI生成无人机时使用的制造商列表
     */
    private static final String[] MANUFACTURERS = {"大疆创新", "亿航智能", "极飞科技", "昊翔", "零度智控", "Parrot", "DJI", "Autel"};

    /**
     * AI生成无人机时使用的型号列表
     */
    private static final String[] MODELS = {"Mavic Pro", "Phantom 4", "Inspire 2", "Spark", "Mini 2", "Air 2S", "FPV", "Matrice 300"};

    /**
     * AI生成无人机时使用的状态列表
     */
    private static final String[] STATUS = {"active", "inactive", "maintenance", "deployed"};

    /**
     * AI生成无人机时使用的描述列表
     */
    private static final String[] DESCRIPTIONS = {
            "高性能航拍无人机，支持4K高清摄像",
            "便携折叠设计，适合户外旅行",
            "专业级无人机，适用于测绘和巡检",
            "入门级无人机，易于操作",
            "长续航无人机，飞行时间超过30分钟",
            "避障功能强大，适合复杂环境"
    };

    /**
     * 获取所有无人机列表
     * 
     * @return 无人机列表，按创建时间降序排列
     */
    @Override
    public List<Drone> getAllDrones() {
        return droneMapper.findAll();
    }

    /**
     * 根据ID获取无人机
     * 
     * @param id 无人机ID
     * @return 无人机实体，不存在返回null
     */
    @Override
    public Drone getDroneById(Long id) {
        return droneMapper.findById(id);
    }

    /**
     * 根据名称搜索无人机
     * 
     * @param name 搜索关键词（支持模糊匹配）
     * @return 匹配的无人机列表
     */
    @Override
    public List<Drone> searchDronesByName(String name) {
        return droneMapper.findByName(name);
    }

    /**
     * 创建新无人机
     * 
     * @param droneDTO 无人机数据传输对象
     * @return 创建成功的无人机实体
     */
    @Override
    @Transactional
    public Drone createDrone(DroneDTO droneDTO) {
        // 将DTO转换为实体
        Drone drone = convertToEntity(droneDTO);
        // 设置创建时间和更新时间
        String now = getCurrentTime();
        drone.setCreatedAt(now);
        drone.setUpdatedAt(now);
        // 设置默认状态为active
        if (drone.getStatus() == null) {
            drone.setStatus("active");
        }
        // 插入数据库
        droneMapper.insert(drone);
        return drone;
    }

    /**
     * 更新无人机信息
     * 
     * @param id 无人机ID
     * @param droneDTO 更新的无人机数据传输对象
     * @return 更新后的无人机实体，不存在返回null
     */
    @Override
    @Transactional
    public Drone updateDrone(Long id, DroneDTO droneDTO) {
        // 查找现有无人机
        Drone existingDrone = droneMapper.findById(id);
        if (existingDrone == null) {
            return null;
        }
        // 更新实体属性
        updateEntityFromDTO(existingDrone, droneDTO);
        // 更新时间戳
        existingDrone.setUpdatedAt(getCurrentTime());
        // 执行更新
        droneMapper.update(existingDrone);
        return existingDrone;
    }

    /**
     * 删除无人机
     * 
     * @param id 无人机ID
     */
    @Override
    @Transactional
    public void deleteDrone(Long id) {
        droneMapper.deleteById(id);
    }

    /**
     * AI自动生成无人机
     * 
     * 使用随机算法从预设列表中选取属性值，自动生成无人机信息
     * 
     * @return 生成的无人机实体
     */
    @Override
    @Transactional
    public Drone generateDroneByAI() {
        Random random = new Random();
        DroneDTO dto = new DroneDTO();
        
        // 生成唯一名称（使用时间戳）
        dto.setName("AI-Generated Drone " + System.currentTimeMillis());
        
        // 随机选择型号
        dto.setModel(MODELS[random.nextInt(MODELS.length)]);
        
        // 随机选择制造商
        dto.setManufacturer(MANUFACTURERS[random.nextInt(MANUFACTURERS.length)]);
        
        // 随机生成重量（1.0-6.0 kg，保留两位小数）
        dto.setWeight(Math.round((1.0 + random.nextDouble() * 5.0) * 100.0) / 100.0);
        
        // 随机生成最大飞行高度（100-5000 m）
        dto.setMaxAltitude(100 + random.nextInt(4900));
        
        // 随机生成最大飞行时间（15-60 min）
        dto.setMaxFlightTime(15 + random.nextInt(45));
        
        // 随机选择描述
        dto.setDescription(DESCRIPTIONS[random.nextInt(DESCRIPTIONS.length)]);
        
        // 随机选择状态
        dto.setStatus(STATUS[random.nextInt(STATUS.length)]);
        
        // 创建无人机
        return createDrone(dto);
    }

    /**
     * 将 DroneDTO 转换为 Drone 实体
     * 
     * @param dto 数据传输对象
     * @return 实体对象
     */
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

    /**
     * 从 DroneDTO 更新 Drone 实体的属性
     * 
     * @param drone 目标实体
     * @param dto 数据源对象
     */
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

    /**
     * 获取当前时间字符串（格式：yyyy-MM-dd HH:mm:ss）
     * 
     * @return 当前时间字符串
     */
    private String getCurrentTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
}
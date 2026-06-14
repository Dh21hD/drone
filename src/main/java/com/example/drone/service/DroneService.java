/**
 * 【服务层 - Service】无人机服务层接口
 * 
 * 工作层：服务层 (Service Layer)
 * 职责：定义无人机业务逻辑的接口方法，作为控制层和数据访问层之间的桥梁。
 * 
 * 定义的业务操作包括：
 * - 查询操作：获取所有无人机、根据ID查询、根据名称搜索
 * - 增删改操作：添加、更新、删除无人机
 * - AI生成：自动生成无人机属性
 * 
 * 实现类：com.example.drone.service.impl.DroneServiceImpl
 */
package com.example.drone.service;

import com.example.drone.dto.DroneDTO;
import com.example.drone.entity.Drone;

import java.util.List;

/**
 * 无人机服务接口
 * 定义无人机管理的业务操作方法
 */
public interface DroneService {

    /**
     * 获取所有无人机列表
     * 
     * @return 无人机列表
     */
    List<Drone> getAllDrones();

    /**
     * 根据ID获取无人机
     * 
     * @param id 无人机ID
     * @return 无人机实体，不存在返回null
     */
    Drone getDroneById(Long id);

    /**
     * 根据名称搜索无人机
     * 
     * @param name 搜索关键词
     * @return 匹配的无人机列表
     */
    List<Drone> searchDronesByName(String name);

    /**
     * 创建新无人机
     * 
     * @param droneDTO 无人机数据传输对象
     * @return 创建成功的无人机实体
     */
    Drone createDrone(DroneDTO droneDTO);

    /**
     * 更新无人机信息
     * 
     * @param id 无人机ID
     * @param droneDTO 更新的无人机数据传输对象
     * @return 更新后的无人机实体，不存在返回null
     */
    Drone updateDrone(Long id, DroneDTO droneDTO);

    /**
     * 删除无人机
     * 
     * @param id 无人机ID
     */
    void deleteDrone(Long id);

    /**
     * AI自动生成无人机
     * 
     * 使用随机算法自动生成无人机的各项属性
     * @return 生成的无人机实体
     */
    Drone generateDroneByAI();
}
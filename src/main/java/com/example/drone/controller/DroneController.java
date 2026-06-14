/**
 * 【控制层 - Controller】无人机管理控制器
 * 
 * 工作层：控制层 (Controller Layer)
 * 职责：处理客户端HTTP请求，调用服务层处理业务逻辑，返回响应结果。
 * 
 * 提供无人机信息管理的 REST API 接口，包括：
 * - GET /api/drones          获取所有无人机列表
 * - GET /api/drones/{id}     根据ID获取单个无人机
 * - GET /api/drones/search   根据名称搜索无人机
 * - POST /api/drones         添加新无人机
 * - PUT /api/drones/{id}     更新无人机信息
 * - DELETE /api/drones/{id}  删除无人机
 * - POST /api/drones/generate AI自动生成无人机
 * 
 * 调用链：Controller → Service → Mapper → Database
 */
package com.example.drone.controller;

import com.example.drone.dto.DroneDTO;
import com.example.drone.dto.ResponseDTO;
import com.example.drone.entity.Drone;
import com.example.drone.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 无人机管理 REST API 控制器
 * 处理所有与无人机相关的 HTTP 请求
 */
@RestController
@RequestMapping("/api/drones")
@Validated
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:5175"})
public class DroneController {

    /**
     * 无人机服务层接口注入
     */
    @Autowired
    private DroneService droneService;

    /**
     * 获取所有无人机列表
     * 
     * @return 包含所有无人机的响应对象
     */
    @GetMapping
    public ResponseDTO<List<Drone>> getAllDrones() {
        List<Drone> drones = droneService.getAllDrones();
        return ResponseDTO.success(drones);
    }

    /**
     * 根据ID获取单个无人机
     * 
     * @param id 无人机ID
     * @return 包含无人机信息的响应对象
     */
    @GetMapping("/{id}")
    public ResponseDTO<Drone> getDroneById(@PathVariable @NotNull Long id) {
        Drone drone = droneService.getDroneById(id);
        if (drone == null) {
            return ResponseDTO.error(404, "无人机不存在");
        }
        return ResponseDTO.success(drone);
    }

    /**
     * 根据名称搜索无人机
     * 
     * @param name 搜索关键词
     * @return 包含匹配无人机列表的响应对象
     */
    @GetMapping("/search")
    public ResponseDTO<List<Drone>> searchDrones(@RequestParam String name) {
        List<Drone> drones = droneService.searchDronesByName(name);
        return ResponseDTO.success(drones);
    }

    /**
     * 添加新无人机
     * 
     * @param droneDTO 无人机数据传输对象
     * @return 包含创建成功的无人机信息的响应对象
     */
    @PostMapping
    public ResponseDTO<Drone> createDrone(@Valid @RequestBody DroneDTO droneDTO) {
        Drone drone = droneService.createDrone(droneDTO);
        return ResponseDTO.success("创建成功", drone);
    }

    /**
     * 更新无人机信息
     * 
     * @param id 无人机ID
     * @param droneDTO 更新的无人机数据传输对象
     * @return 包含更新后无人机信息的响应对象
     */
    @PutMapping("/{id}")
    public ResponseDTO<Drone> updateDrone(@PathVariable @NotNull Long id, @Valid @RequestBody DroneDTO droneDTO) {
        Drone drone = droneService.updateDrone(id, droneDTO);
        if (drone == null) {
            return ResponseDTO.error(404, "无人机不存在");
        }
        return ResponseDTO.success("更新成功", drone);
    }

    /**
     * 删除无人机
     * 
     * @param id 无人机ID
     * @return 包含删除成功消息的响应对象
     */
    @DeleteMapping("/{id}")
    public ResponseDTO<Void> deleteDrone(@PathVariable @NotNull Long id) {
        droneService.deleteDrone(id);
        return ResponseDTO.success("删除成功", null);
    }

    /**
     * AI自动生成无人机
     * 
     * 使用随机算法生成无人机属性
     * @return 包含生成的无人机信息的响应对象
     */
    @PostMapping("/generate")
    public ResponseDTO<Drone> generateDrone() {
        Drone drone = droneService.generateDroneByAI();
        return ResponseDTO.success("AI生成成功", drone);
    }
}
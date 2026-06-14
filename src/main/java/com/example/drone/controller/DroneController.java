/**
 * 【Controller层】无人机控制器
 * 
 * 前后端不分离版本：
 * - 返回 Thymeleaf 视图页面
 * - 使用 Model 传递数据到视图
 */
package com.example.drone.controller;

import com.example.drone.dto.DroneDTO;
import com.example.drone.entity.Drone;
import com.example.drone.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class DroneController {

    @Autowired
    private DroneService droneService;

    /**
     * 主页面 - 显示无人机列表
     * 
     * @param model 用于传递数据到视图
     * @return 视图页面名称（index.html）
     */
    @GetMapping("/")
    public String index(Model model) {
        List<Drone> drones = droneService.getAllDrones();
        model.addAttribute("drones", drones);
        return "index";
    }

    /**
     * 搜索无人机
     * 
     * @param name 搜索关键词
     * @param model 数据模型
     * @return 视图页面
     */
    @GetMapping("/search")
    public String search(@RequestParam(required = false) String name, Model model) {
        List<Drone> drones;
        if (name != null && !name.trim().isEmpty()) {
            drones = droneService.searchDronesByName(name);
        } else {
            drones = droneService.getAllDrones();
        }
        model.addAttribute("drones", drones);
        model.addAttribute("searchName", name);
        return "index";
    }

    /**
     * 显示添加表单页面
     * 
     * @param model 数据模型
     * @return 表单视图页面
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("drone", new DroneDTO());
        model.addAttribute("isEdit", false);
        return "form";
    }

    /**
     * 显示编辑表单页面
     * 
     * @param id 无人机ID
     * @param model 数据模型
     * @return 表单视图页面
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Drone drone = droneService.getDroneById(id);
        if (drone == null) {
            return "redirect:/";
        }
        DroneDTO dto = new DroneDTO();
        dto.setName(drone.getName());
        dto.setModel(drone.getModel());
        dto.setManufacturer(drone.getManufacturer());
        dto.setWeight(drone.getWeight());
        dto.setMaxAltitude(drone.getMaxAltitude());
        dto.setMaxFlightTime(drone.getMaxFlightTime());
        dto.setDescription(drone.getDescription());
        dto.setStatus(drone.getStatus());
        
        model.addAttribute("drone", dto);
        model.addAttribute("droneId", id);
        model.addAttribute("isEdit", true);
        return "form";
    }

    /**
     * 保存无人机（添加）
     * 
     * @param droneDTO 表单数据
     * @param redirectAttributes 重定向属性
     * @return 重定向到主页
     */
    @PostMapping("/save")
    public String save(DroneDTO droneDTO, RedirectAttributes redirectAttributes) {
        droneService.createDrone(droneDTO);
        redirectAttributes.addFlashAttribute("message", "添加成功！");
        return "redirect:/";
    }

    /**
     * 更新无人机（编辑）
     * 
     * @param id 无人机ID
     * @param droneDTO 表单数据
     * @param redirectAttributes 重定向属性
     * @return 重定向到主页
     */
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, DroneDTO droneDTO, 
                         RedirectAttributes redirectAttributes) {
        droneService.updateDrone(id, droneDTO);
        redirectAttributes.addFlashAttribute("message", "更新成功！");
        return "redirect:/";
    }

    /**
     * 删除无人机
     * 
     * @param id 无人机ID
     * @param redirectAttributes 重定向属性
     * @return 重定向到主页
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        droneService.deleteDrone(id);
        redirectAttributes.addFlashAttribute("message", "删除成功！");
        return "redirect:/";
    }

    /**
     * AI生成无人机
     * 
     * @param redirectAttributes 重定向属性
     * @return 重定向到主页
     */
    @GetMapping("/generate")
    public String generate(RedirectAttributes redirectAttributes) {
        droneService.generateDroneByAI();
        redirectAttributes.addFlashAttribute("message", "AI生成成功！");
        return "redirect:/";
    }
}
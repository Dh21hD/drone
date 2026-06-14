/**
 * 【Mapper接口】无人机数据访问层
 * 
 * 使用 MyBatis 进行数据库操作
 * 定义 CRUD 方法
 */
package com.example.drone.mapper;

import com.example.drone.entity.Drone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DroneMapper {
    List<Drone> findAll();
    Drone findById(Long id);
    List<Drone> findByName(@Param("name") String name);
    int insert(Drone drone);
    int update(Drone drone);
    int deleteById(Long id);
}
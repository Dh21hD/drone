/**
 * 【数据访问层 - Mapper】无人机数据访问层接口
 * 
 * 工作层：数据访问层 (Data Access Layer / Mapper Layer)
 * 职责：定义无人机数据访问的方法，使用 MyBatis 框架进行数据库操作。
 * 
 * 对应的 SQL 映射文件位于 src/main/resources/mapper/DroneMapper.xml
 * 
 * 提供的数据库操作：
 * - findAll()      查询所有无人机
 * - findById()     根据ID查询无人机
 * - findByName()   根据名称模糊搜索
 * - insert()       插入新无人机
 * - update()       更新无人机信息
 * - deleteById()   删除无人机
 */
package com.example.drone.mapper;

import com.example.drone.entity.Drone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 无人机 Mapper 接口
 * 定义无人机数据访问的 CRUD 方法
 */
@Mapper
public interface DroneMapper {

    /**
     * 查询所有无人机
     * 
     * @return 无人机列表，按创建时间降序排列
     */
    List<Drone> findAll();

    /**
     * 根据ID查询无人机
     * 
     * @param id 无人机ID
     * @return 无人机实体，不存在返回null
     */
    Drone findById(Long id);

    /**
     * 根据名称模糊搜索无人机
     * 
     * @param name 搜索关键词
     * @return 匹配的无人机列表
     */
    List<Drone> findByName(@Param("name") String name);

    /**
     * 插入新无人机
     * 
     * @param drone 无人机实体
     * @return 影响的行数
     */
    int insert(Drone drone);

    /**
     * 更新无人机信息
     * 
     * @param drone 无人机实体（包含ID）
     * @return 影响的行数
     */
    int update(Drone drone);

    /**
     * 根据ID删除无人机
     * 
     * @param id 无人机ID
     * @return 影响的行数
     */
    int deleteById(Long id);
}
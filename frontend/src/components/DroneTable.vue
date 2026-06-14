<template>
  <!-- 
    【无人机列表表格组件】展示无人机数据
    
    组件职责：
    1. 以表格形式展示无人机列表
    2. 动态渲染状态标签（带颜色）
    3. 提供编辑和删除操作按钮
    
    数据流向：
    父组件传入 drones → 渲染表格 → 用户操作 → 触发事件通知父组件
  -->
  <table class="table table-bordered table-striped">
    <!-- 表格头部 -->
    <thead>
      <tr>
        <th>ID</th>
        <th>名称</th>
        <th>型号</th>
        <th>制造商</th>
        <th>重量(kg)</th>
        <th>最大高度(m)</th>
        <th>飞行时间(min)</th>
        <th>状态</th>
        <th>操作</th>
      </tr>
    </thead>
    <!-- 表格主体 -->
    <tbody>
      <!-- 
        循环渲染无人机列表
        v-for: 遍历 drones 数组
        :key: 使用 id 作为唯一标识，优化列表渲染性能
      -->
      <tr v-for="drone in drones" :key="drone.id">
        <td>{{ drone.id }}</td>
        <td>{{ drone.name }}</td>
        <td>{{ drone.model }}</td>
        <td>{{ drone.manufacturer }}</td>
        <td>{{ drone.weight }}</td>
        <td>{{ drone.maxAltitude }}</td>
        <td>{{ drone.maxFlightTime }}</td>
        <td>
          <!-- 
            状态标签：动态绑定样式类
            getStatusClass: 根据状态值返回对应的CSS类名
            getStatusText: 根据状态值返回中文显示文本
          -->
          <span :class="getStatusClass(drone.status)" class="badge">{{ getStatusText(drone.status) }}</span>
        </td>
        <td>
          <!-- 
            操作按钮：触发事件通知父组件
            $emit('edit', drone): 传递完整的无人机对象
            $emit('delete', drone.id): 只传递ID
          -->
          <button @click="$emit('edit', drone)" class="btn btn-sm btn-warning mr-1">编辑</button>
          <button @click="$emit('delete', drone.id)" class="btn btn-sm btn-danger">删除</button>
        </td>
      </tr>
    </tbody>
  </table>
</template>

<script setup>
/**
 * 无人机表格组件脚本部分
 */

/**
 * 定义组件属性
 * 
 * @param {Array} drones - 无人机列表数据（必填）
 */
const props = defineProps({
  drones: {
    type: Array,
    required: true
  }
})

/**
 * 定义组件事件
 * 
 * @event edit - 编辑事件，携带无人机对象
 * @event delete - 删除事件，携带无人机ID
 */
const emit = defineEmits(['edit', 'delete'])

/**
 * 根据状态获取CSS样式类名
 * 
 * @param {String} status - 状态值
 * @returns {String} CSS类名
 */
const getStatusClass = (status) => {
  switch(status) {
    case 'active':       // 正常状态 - 绿色
      return 'badge-success'
    case 'inactive':     // 停用状态 - 灰色
      return 'badge-secondary'
    case 'maintenance':  // 维护中 - 橙色
      return 'badge-warning'
    case 'deployed':     // 已部署 - 蓝色
      return 'badge-info'
    default:             // 默认 - 黑色
      return 'badge-dark'
  }
}

/**
 * 根据状态获取中文显示文本
 * 
 * @param {String} status - 状态值
 * @returns {String} 中文文本
 */
const getStatusText = (status) => {
  switch(status) {
    case 'active':
      return '正常'
    case 'inactive':
      return '停用'
    case 'maintenance':
      return '维护中'
    case 'deployed':
      return '已部署'
    default:
      return status
  }
}
</script>

<template>
  <!-- 
    【主应用组件】无人机信息管理系统主界面
    
    组件结构：
    1. 顶部标题区域
    2. 搜索和操作按钮区域
    3. 无人机列表表格
    4. 添加/编辑模态框表单
    
    功能模块：
    - 数据展示：表格展示无人机列表
    - 搜索功能：根据名称模糊搜索
    - 添加功能：新增无人机记录
    - 编辑功能：修改现有无人机信息
    - 删除功能：删除无人机记录
    - AI生成：自动生成无人机数据
  -->
  <div class="container mt-5">
    <!-- 页面标题 -->
    <h2 class="text-center mb-4">无人机信息管理系统</h2>
    
    <!-- 搜索和操作按钮区域 -->
    <div class="row mb-4">
      <!-- 搜索输入框 -->
      <div class="col-md-6">
        <input 
          v-model="searchName" 
          type="text" 
          class="form-control" 
          placeholder="搜索无人机名称" 
          @keyup.enter="searchDrones"
        >
      </div>
      <!-- 操作按钮组 -->
      <div class="col-md-6">
        <button @click="searchDrones" class="btn btn-primary mr-2">搜索</button>
        <button @click="loadAllDrones" class="btn btn-secondary mr-2">显示全部</button>
        <button @click="generateDrone" class="btn btn-success">AI生成</button>
        <button @click="openAddModal" class="btn btn-info ml-2">添加无人机</button>
      </div>
    </div>

    <!-- 无人机列表表格 -->
    <table class="table table-bordered table-striped">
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
      <tbody>
        <!-- 循环渲染无人机列表 -->
          <!-- key属性，用于优化列表渲染 -->
          <!-- 每个无人机的唯一标识，这里使用ID -->
        <tr v-for="drone in drones" :key="drone.id">
          <td>{{ drone.id }}</td>
          <td>{{ drone.name }}</td>
          <td>{{ drone.model }}</td>
          <td>{{ drone.manufacturer }}</td>
          <td>{{ drone.weight }}</td>
          <td>{{ drone.maxAltitude }}</td>
          <td>{{ drone.maxFlightTime }}</td>
          <td>
            <!-- 状态标签，动态绑定样式 -->
            <span :class="getStatusClass(drone.status)" class="badge">{{ getStatusText(drone.status) }}</span>
          </td>
          <td>
            <button @click="editDrone(drone)" class="btn btn-sm btn-warning mr-1">编辑</button>
            <button @click="deleteDrone(drone.id)" class="btn btn-sm btn-danger">删除</button>
          </td>
        </tr>
      </tbody>
    </table>

    <!-- 添加/编辑模态框 -->
    <div 
      class="modal" 
      :class="{ 'show': showAddModal }" 
      :style="{ display: showAddModal ? 'flex' : 'none' }" 
      @click.self="closeModal"
    >
      <div class="simple-form">
        <!-- 名称输入 -->
        <div class="form-row">
          <label>名称</label>
          <input v-model="formData.name" type="text" placeholder="请输入无人机名称" required>
        </div>
        <!-- 型号输入 -->
        <div class="form-row">
          <label>型号</label>
          <input v-model="formData.model" type="text" placeholder="请输入型号" required>
        </div>
        <!-- 制造商输入 -->
        <div class="form-row">
          <label>制造商</label>
          <input v-model="formData.manufacturer" type="text" placeholder="请输入制造商" required>
        </div>
        <!-- 重量输入 -->
        <div class="form-row">
          <label>重量</label>
          <input v-model.number="formData.weight" type="number" step="0.01" placeholder="单位：kg" required>
        </div>
        <!-- 最大飞行高度输入 -->
        <div class="form-row">
          <label>最大飞行高度</label>
          <input v-model.number="formData.maxAltitude" type="number" placeholder="单位：米" required>
        </div>
        <!-- 最大飞行时间输入 -->
        <div class="form-row">
          <label>最大飞行时间</label>
          <input v-model.number="formData.maxFlightTime" type="number" placeholder="单位：分钟" required>
        </div>
        <!-- 描述输入 -->
        <div class="form-row">
          <label>描述</label>
          <textarea v-model="formData.description" placeholder="请输入描述信息" rows="2"></textarea>
        </div>
        <!-- 状态选择 -->
        <div class="form-row">
          <label>状态</label>
          <select v-model="formData.status">
            <option value="active">正常</option>
            <option value="inactive">停用</option>
            <option value="maintenance">维护中</option>
            <option value="deployed">已部署</option>
          </select>
        </div>
        <!-- 表单按钮组 -->
        <div class="form-buttons">
          <button type="button" @click="closeModal">关闭</button>
          <button type="button" @click="saveDrone">保存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
/**
 * 【脚本部分】无人机管理组件逻辑
 * 
 * 使用 Vue 3 组合式 API (Composition API)
 * 
 * 核心功能：
 * 1. 数据获取：从后端 API 获取无人机列表
 * 2. 数据展示：渲染表格列表
 * 3. 搜索过滤：根据名称搜索
 * 4. 添加/编辑：通过模态框表单操作
 * 5. 删除：删除指定无人机
 * 6. AI生成：调用后端接口生成随机无人机
 * 
 * 技术要点：
 * - ref(): 创建响应式变量
 * - onMounted(): 组件挂载时执行初始化
 * - axios: 发送 HTTP 请求
 * - 模板语法: v-model, v-for, @click 等
 */

// 导入 Vue 组合式 API 和 axios
import { ref, onMounted } from 'vue'
import axios from 'axios'

/**
 * 响应式状态定义
 */
const drones = ref([])           // 无人机列表数据
const searchName = ref('')       // 搜索关键词
const showAddModal = ref(false)  // 模态框显示状态
const isEdit = ref(false)        // 是否为编辑模式
const formData = ref({           // 表单数据
  id: null,
  name: '',
  model: '',
  manufacturer: '',
  weight: 0,
  maxAltitude: 0,
  maxFlightTime: 0,
  description: '',
  status: 'active'
})

/**
 * 加载所有无人机列表
 * 
 * 调用 API: GET /api/drones
 * 成功后更新 drones 列表
 */
const loadAllDrones = () => {
  axios.get('/api/drones')
    .then(response => {
      drones.value = response.data.data
    })
    .catch(error => {
      console.error('加载无人机列表失败:', error)
    })
}

/**
 * 根据名称搜索无人机
 * 
 * 如果搜索关键词为空，则加载全部数据
 * 否则调用搜索 API: GET /api/drones/search?name=xxx
 */
const searchDrones = () => {
  if (!searchName.value.trim()) {
    loadAllDrones()
    return
  }
  axios.get('/api/drones/search', {
    params: { name: searchName.value }
  })
  .then(response => {
    drones.value = response.data.data
  })
  .catch(error => {
    console.error('搜索失败:', error)
  })
}

/**
 * AI生成无人机
 * 
 * 调用 API: POST /api/drones/generate
 * 将生成的无人机插入列表头部
 */
const generateDrone = () => {
  axios.post('/api/drones/generate')
    .then(response => {
      drones.value.unshift(response.data.data)
      alert('AI生成无人机成功！')
    })
    .catch(error => {
      console.error('生成失败:', error)
    })
}

/**
 * 打开添加模态框
 * 
 * 重置表单数据，设置为添加模式
 */
const openAddModal = () => {
  isEdit.value = false
  formData.value = {
    id: null,
    name: '',
    model: '',
    manufacturer: '',
    weight: 0,
    maxAltitude: 0,
    maxFlightTime: 0,
    description: '',
    status: 'active'
  }
  showAddModal.value = true
}

/**
 * 打开编辑模态框
 * 
 * 将选中的无人机数据填充到表单，设置为编辑模式
 * 
 * @param {Object} drone - 要编辑的无人机对象
 */
const editDrone = (drone) => {
  isEdit.value = true
  formData.value = {
    id: drone.id,
    name: drone.name,
    model: drone.model,
    manufacturer: drone.manufacturer,
    weight: drone.weight,
    maxAltitude: drone.maxAltitude,
    maxFlightTime: drone.maxFlightTime,
    description: drone.description,
    status: drone.status
  }
  showAddModal.value = true
}

/**
 * 关闭模态框
 */
const closeModal = () => {
  showAddModal.value = false
}

/**
 * 保存无人机（添加或更新）
 * 
 * 根据 isEdit 判断是添加还是更新操作
 * 添加: POST /api/drones
 * 更新: PUT /api/drones/{id}
 */
const saveDrone = () => {
  // 表单验证：必填字段检查
  if (!formData.value.name || !formData.value.model || !formData.value.manufacturer) {
    alert('请填写必填字段')
    return
  }
  
  // 编辑模式：更新操作
  if (isEdit.value) {
    axios.put(`/api/drones/${formData.value.id}`, formData.value)
      .then(response => {
        loadAllDrones()
        closeModal()
        alert('更新成功！')
      })
      .catch(error => {
        console.error('更新失败:', error)
      })
  } else {
    // 添加模式：新增操作
    axios.post('/api/drones', formData.value)
      .then(response => {
        drones.value.unshift(response.data.data)
        closeModal()
        alert('添加成功！')
      })
      .catch(error => {
        console.error('添加失败:', error)
      })
  }
}

/**
 * 删除无人机
 * 
 * 调用 API: DELETE /api/drones/{id}
 * 删除前确认，删除后刷新列表
 * 
 * @param {number} id - 要删除的无人机ID
 */
const deleteDrone = (id) => {
  if (!confirm('确定要删除此无人机吗？')) {
    return
  }
  axios.delete(`/api/drones/${id}`)
    .then(response => {
      loadAllDrones()
      alert('删除成功！')
    })
    .catch(error => {
      console.error('删除失败:', error)
    })
}

/**
 * 根据状态获取对应的样式类名
 * 
 * @param {string} status - 状态值
 * @returns {string} 样式类名
 */
const getStatusClass = (status) => {
  switch(status) {
    case 'active': return 'badge-success'
    case 'inactive': return 'badge-secondary'
    case 'maintenance': return 'badge-warning'
    case 'deployed': return 'badge-info'
    default: return 'badge-dark'
  }
}

/**
 * 根据状态获取对应的中文文本
 * 
 * @param {string} status - 状态值
 * @returns {string} 中文状态文本
 */
const getStatusText = (status) => {
  switch(status) {
    case 'active': return '正常'
    case 'inactive': return '停用'
    case 'maintenance': return '维护中'
    case 'deployed': return '已部署'
    default: return status
  }
}

/**
 * 组件挂载时执行初始化
 * 
 * 加载无人机列表数据
 */
onMounted(() => {
  loadAllDrones()
})
</script>

<style scoped>
/**
 * 【样式部分】无人机管理组件样式
 * 
 * 样式结构：
 * 1. 容器样式
 * 2. 标题样式
 * 3. 按钮样式（各种颜色变体）
 * 4. 表格样式
 * 5. 状态标签样式（badge）
 * 6. 模态框样式
 * 7. 表单样式
 * 8. 响应式样式（移动端适配）
 * 
 * 设计特点：
 * - 使用渐变色背景
 * - 圆角设计
 * - 阴影效果
 * - 悬停动画
 * - 响应式布局
 */

/* 容器样式 */
.container {
  max-width: 1400px;
  padding: 20px;
}

/* 标题样式 */
h2 {
  font-size: 2.5rem;
  font-weight: 700;
  color: #2c3e50;
  margin-bottom: 30px;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1);
}

/* 搜索栏区域样式 */
.row {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 25px;
  border-radius: 15px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
  margin-bottom: 30px;
}

/* 输入框样式 */
.form-control {
  border-radius: 10px;
  border: 2px solid #e0e0e0;
  padding: 12px 20px;
  font-size: 1rem;
  transition: all 0.3s ease;
}

.form-control:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 0.2rem rgba(102, 126, 234, 0.25);
}

/* 按钮基础样式 */
.btn {
  border-radius: 10px;
  padding: 10px 25px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  transition: all 0.3s ease;
  border: none;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.15);
}

.btn:active {
  transform: translateY(0);
}

/* 按钮颜色变体 */
.btn-primary {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.btn-secondary {
  background: linear-gradient(135deg, #a8a8a8 0%, #8a8a8a 100%);
}

.btn-success {
  background: linear-gradient(135deg, #56ab2f 0%, #a8e063 100%);
}

.btn-info {
  background: linear-gradient(135deg, #00c6ff 0%, #0072ff 100%);
}

.btn-warning {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.btn-danger {
  background: linear-gradient(135deg, #eb3349 0%, #f45c43 100%);
}

/* 表格样式 */
.table {
  background: white;
  border-radius: 15px;
  overflow: hidden;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
}

.table thead {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.table thead th {
  padding: 18px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  border: none;
}

.table tbody tr {
  transition: all 0.3s ease;
}

.table tbody tr:hover {
  background-color: #f8f9fa;
  transform: scale(1.01);
}

.table tbody td {
  padding: 15px 18px;
  vertical-align: middle;
  border: none;
  border-bottom: 1px solid #e9ecef;
}

/* 状态标签样式 */
.badge {
  padding: 8px 16px;
  border-radius: 20px;
  font-weight: 600;
  font-size: 0.85rem;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.badge-success {
  background: linear-gradient(135deg, #56ab2f 0%, #a8e063 100%);
  color: white;
}

.badge-secondary {
  background: linear-gradient(135deg, #a8a8a8 0%, #8a8a8a 100%);
  color: white;
}

.badge-warning {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  color: white;
}

.badge-info {
  background: linear-gradient(135deg, #00c6ff 0%, #0072ff 100%);
  color: white;
}

.badge-dark {
  background: linear-gradient(135deg, #434343 0%, #000000 100%);
  color: white;
}

/* 模态框样式 */
.modal {
  z-index: 1050;
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: rgba(0, 0, 0, 0.3);
}

/* 表单容器样式 */
.simple-form {
  background: white;
  padding: 25px;
  border-radius: 8px;
  width: 420px;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.form-row {
  display: flex;
  align-items: center;
  gap: 10px;
}

.form-row label {
  width: 100px;
  font-size: 14px;
  color: #333;
  text-align: right;
  flex-shrink: 0;
}

.form-row input,
.form-row textarea,
.form-row select {
  flex: 1;
  padding: 8px 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  outline: none;
}

.form-row input:focus,
.form-row textarea:focus,
.form-row select:focus {
  border-color: #667eea;
}

.form-row textarea {
  resize: none;
  min-height: 50px;
}

/* 表单按钮组 */
.form-buttons {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}

.form-buttons button {
  flex: 1;
  padding: 10px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.form-buttons button:first-child {
  background: #e0e0e0;
  color: #333;
}

.form-buttons button:last-child {
  background: #667eea;
  color: white;
}

/* 间距辅助类 */
.mr-1 {
  margin-right: 0.5rem;
}

.mr-2 {
  margin-right: 0.75rem;
}

.ml-2 {
  margin-left: 0.75rem;
}

/* 空状态样式（未使用但预留） */
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #6c757d;
}

.empty-state h3 {
  font-size: 1.5rem;
  margin-bottom: 15px;
  color: #2c3e50;
}

.empty-state p {
  font-size: 1.1rem;
  margin-bottom: 20px;
}

.empty-state .btn {
  padding: 12px 30px;
  font-size: 1.1rem;
}

/* 响应式样式（移动端适配） */
@media (max-width: 768px) {
  h2 {
    font-size: 1.8rem;
  }
  
  .row {
    padding: 15px;
  }
  
  .btn {
    padding: 8px 15px;
    font-size: 0.9rem;
  }
  
  .table {
    font-size: 0.9rem;
  }
  
  .table thead th,
  .table tbody td {
    padding: 10px;
  }
}
</style>

/**
 * 【组合式函数】无人机数据管理逻辑
 * 
 * 文件职责：
 * - 封装所有与无人机相关的业务逻辑
 * - 管理无人机数据状态
 * - 提供数据操作方法（增删改查）
 * - 处理与后端API的通信
 * 
 * 技术实现：
 * - 使用 Vue 3 Composition API
 * - 使用 axios 进行 HTTP 请求
 * - 使用 ref 创建响应式状态
 * 
 * 数据流向：
 * API响应 → 更新响应式状态 → 触发组件重新渲染
 */
import { ref, onMounted } from 'vue'
import axios from 'axios'

/**
 * 无人机管理组合式函数
 * 
 * @returns {Object} 包含状态和方法的对象
 */
export function useDrone() {
  // ==================== 响应式状态定义 ====================

  /**
   * 无人机列表数据
   * @type {ref<Array>} - 存储所有无人机信息
   */
  const drones = ref([])

  /**
   * 搜索关键词
   * @type {ref<String>} - 用于模糊搜索无人机名称
   */
  const searchName = ref('')

  /**
   * 表单弹窗显示状态
   * @type {ref<Boolean>} - true显示弹窗，false隐藏弹窗
   */
  const showAddModal = ref(false)

  /**
   * 当前操作模式
   * @type {ref<Boolean>} - true为编辑模式，false为添加模式
   */
  const isEdit = ref(false)

  /**
   * 表单数据
   * @type {ref<Object>} - 存储添加/编辑表单的输入数据
   */
  const formData = ref({
    id: null,              // 无人机ID（编辑时使用）
    name: '',              // 名称
    model: '',             // 型号
    manufacturer: '',      // 制造商
    weight: 0,             // 重量（kg）
    maxAltitude: 0,        // 最大飞行高度（米）
    maxFlightTime: 0,      // 最大飞行时间（分钟）
    description: '',       // 描述
    status: 'active'       // 状态（默认正常）
  })

  // ==================== API调用方法 ====================

  /**
   * 加载所有无人机列表
   * 
   * 调用后端API: GET /api/drones
   * 成功后更新 drones 状态
   */
  const loadAllDrones = () => {
    axios.get('/api/drones')
      .then(response => {
        // 将响应数据赋值给 drones 状态
        drones.value = response.data.data
      })
      .catch(error => {
        console.error('加载无人机列表失败:', error)
      })
  }

  /**
   * 根据名称搜索无人机
   * 
   * @param {String} name - 搜索关键词
   * 
   * 调用后端API: GET /api/drones/search?name=xxx
   * 如果关键词为空，则调用 loadAllDrones 加载全部数据
   */
  const searchDrones = (name) => {
    // 如果搜索关键词为空，加载全部数据
    if (!name || !name.trim()) {
      loadAllDrones()
      return
    }
    axios.get('/api/drones/search', {
      params: { name }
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
   * 调用后端API: POST /api/drones/generate
   * 将生成的无人机插入列表头部（最新的在最前面）
   */
  const generateDrone = () => {
    axios.post('/api/drones/generate')
      .then(response => {
        // 使用 unshift 将新数据插入数组头部
        drones.value.unshift(response.data.data)
        alert('AI生成无人机成功！')
      })
      .catch(error => {
        console.error('生成失败:', error)
      })
  }

  // ==================== 表单弹窗操作 ====================

  /**
   * 打开添加模态框
   * 
   * 重置表单数据为初始状态，设置为添加模式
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
    // 将选中的无人机数据复制到表单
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
   * 
   * 仅隐藏弹窗，不修改表单数据
   */
  const closeModal = () => {
    showAddModal.value = false
  }

  /**
   * 保存无人机（添加或更新）
   * 
   * 根据 isEdit 判断是添加还是更新操作：
   * - 添加: POST /api/drones
   * - 更新: PUT /api/drones/{id}
   * 
   * @param {Object} data - 表单数据
   */
  const saveDrone = (data) => {
    // 编辑模式：执行更新操作
    if (isEdit.value) {
      axios.put(`/api/drones/${data.id}`, data)
        .then(() => {
          // 更新成功后重新加载列表
          loadAllDrones()
          closeModal()
          alert('更新成功！')
        })
        .catch(error => {
          console.error('更新失败:', error)
        })
    } else {
      // 添加模式：执行新增操作
      axios.post('/api/drones', data)
        .then(response => {
          // 将新添加的无人机插入列表头部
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
   * 调用后端API: DELETE /api/drones/{id}
   * 删除前弹出确认对话框，删除后刷新列表
   * 
   * @param {Number} id - 要删除的无人机ID
   */
  const deleteDrone = (id) => {
    // 确认删除
    if (!confirm('确定要删除此无人机吗？')) {
      return
    }
    axios.delete(`/api/drones/${id}`)
      .then(() => {
        // 删除成功后重新加载列表
        loadAllDrones()
        alert('删除成功！')
      })
      .catch(error => {
        console.error('删除失败:', error)
      })
  }

  // ==================== 初始化 ====================

  /**
   * 组件挂载时执行初始化
   * 
   * 在 Vue 组件挂载到 DOM 后自动调用，加载无人机列表数据
   */
  onMounted(() => {
    loadAllDrones()
  })

  // ==================== 返回状态和方法 ====================

  /**
   * 返回暴露给外部使用的状态和方法
   */
  return {
    // 状态
    drones,
    searchName,
    showAddModal,
    isEdit,
    formData,
    // 方法
    loadAllDrones,
    searchDrones,
    generateDrone,
    openAddModal,
    editDrone,
    closeModal,
    saveDrone,
    deleteDrone
  }
}

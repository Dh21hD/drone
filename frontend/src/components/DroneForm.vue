<template>
  <!-- 
    【表单弹窗组件】添加/编辑无人机表单
    
    组件职责：
    1. 显示模态框表单
    2. 处理表单输入和验证
    3. 支持添加和编辑两种模式
    
    使用方式：
    - 添加模式：传入空的 initialData
    - 编辑模式：传入待编辑的无人机数据
    
    事件：
    - close: 关闭弹窗
    - save: 保存数据
  -->
  <div
    class="modal"
    :class="{ 'show': visible }"
    :style="{ display: visible ? 'flex' : 'none' }"
    @click.self="$emit('close')"  
  >
    <div class="simple-form">
      <!-- 名称输入 -->
      <div class="form-row">
        <label>名称</label>
        <input v-model="form.name" type="text" placeholder="请输入无人机名称" required>
      </div>
      <!-- 型号输入 -->
      <div class="form-row">
        <label>型号</label>
        <input v-model="form.model" type="text" placeholder="请输入型号" required>
      </div>
      <!-- 制造商输入 -->
      <div class="form-row">
        <label>制造商</label>
        <input v-model="form.manufacturer" type="text" placeholder="请输入制造商" required>
      </div>
      <!-- 重量输入（数字类型） -->
      <div class="form-row">
        <label>重量</label>
        <input v-model.number="form.weight" type="number" step="0.01" placeholder="单位：kg" required>
      </div>
      <!-- 最大飞行高度输入 -->
      <div class="form-row">
        <label>最大飞行高度</label>
        <input v-model.number="form.maxAltitude" type="number" placeholder="单位：米" required>
      </div>
      <!-- 最大飞行时间输入 -->
      <div class="form-row">
        <label>最大飞行时间</label>
        <input v-model.number="form.maxFlightTime" type="number" placeholder="单位：分钟" required>
      </div>
      <!-- 描述输入（多行文本） -->
      <div class="form-row">
        <label>描述</label>
        <textarea v-model="form.description" placeholder="请输入描述信息" rows="2"></textarea>
      </div>
      <!-- 状态选择 -->
      <div class="form-row">
        <label>状态</label>
        <select v-model="form.status">
          <option value="active">正常</option>
          <option value="inactive">停用</option>
          <option value="maintenance">维护中</option>
          <option value="deployed">已部署</option>
        </select>
      </div>
      <!-- 表单按钮组 -->
      <div class="form-buttons">
        <button type="button" @click="$emit('close')">关闭</button>
        <button type="button" @click="handleSave">保存</button>
      </div>
    </div>
  </div>
</template>

<script setup>
/**
 * 表单弹窗组件脚本部分
 */
import { ref, watch } from 'vue'

/**
 * 定义组件属性
 * 
 * @param {Boolean} visible - 弹窗显示状态
 * @param {Object} initialData - 初始表单数据
 */
const props = defineProps({
  visible: {
    type: Boolean,
    default: false
  },
  initialData: {
    type: Object,
    default: () => ({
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
  }
})

/**
 * 定义组件事件
 * 
 * @event close - 关闭弹窗
 * @event save - 保存表单数据
 */
const emit = defineEmits(['close', 'save'])

/**
 * 表单数据本地状态
 * 
 * 使用本地状态是为了避免直接修改父组件传递的 props
 */
const form = ref({ ...props.initialData })

/**
 * 监听初始数据变化
 * 
 * 当父组件传入的 initialData 变化时（如切换编辑对象），同步更新本地表单
 * { deep: true } 表示深度监听对象内部属性变化
 */
watch(() => props.initialData, (newVal) => {
  form.value = { ...newVal }
}, { deep: true })

/**
 * 处理保存操作
 * 
 * 1. 表单验证：检查必填字段
 * 2. 通过事件将表单数据传递给父组件
 */
const handleSave = () => {
  // 必填字段验证
  if (!form.value.name || !form.value.model || !form.value.manufacturer) {
    alert('请填写必填字段')
    return
  }
  // 触发保存事件，传递表单数据的副本
  emit('save', { ...form.value })
}
</script>

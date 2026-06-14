<template>
  <!-- 
    【搜索栏组件】无人机搜索和操作按钮区域
    
    组件职责：
    1. 提供搜索输入框，支持按名称搜索无人机
    2. 提供操作按钮：搜索、显示全部、AI生成、添加无人机
    
    数据流向：
    用户输入 → 触发事件 → 父组件响应
  -->
  <div class="row mb-4">
    <!-- 搜索输入框区域 -->
    <div class="col-md-6">
      <input
        v-model="keyword"           <!-- 双向绑定搜索关键词 -->
        type="text" 
        class="form-control" 
        placeholder="搜索无人机名称" 
        @keyup.enter="handleSearch" <!-- 回车键触发搜索 -->
      >
    </div>
    <!-- 操作按钮组 -->
    <div class="col-md-6">
      <button @click="handleSearch" class="btn btn-primary mr-2">搜索</button>
      <button @click="$emit('loadAll')" class="btn btn-secondary mr-2">显示全部</button>
      <button @click="$emit('generate')" class="btn btn-success">AI生成</button>
      <button @click="$emit('add')" class="btn btn-info ml-2">添加无人机</button>
    </div>
  </div>
</template>

<script setup>
/**
 * 搜索栏组件脚本部分
 * 
 * 使用 Vue 3 Composition API
 */
import { ref, watch } from 'vue'

/**
 * 定义组件属性（从父组件接收的数据）
 */
const props = defineProps({
  searchName: {
    type: String,
    default: ''
  }
})

/**
 * 定义组件事件（向父组件发送的事件）
 * 
 * 事件列表：
 * - search: 搜索事件，携带搜索关键词
 * - loadAll: 加载全部数据
 * - generate: AI生成无人机
 * - add: 打开添加弹窗
 */
const emit = defineEmits(['search', 'loadAll', 'generate', 'add'])

/**
 * 搜索关键词本地状态
 * 
 * 使用本地状态是为了避免直接修改父组件传递的 props
 */
const keyword = ref(props.searchName)

/**
 * 监听父组件传入的 searchName 变化
 * 
 * 当父组件的搜索关键词改变时，同步更新本地状态
 */
watch(() => props.searchName, (val) => {
  keyword.value = val
})

/**
 * 处理搜索操作
 * 
 * 将搜索关键词通过事件传递给父组件
 */
const handleSearch = () => {
  emit('search', keyword.value)
}
</script>

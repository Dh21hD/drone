/**
 * 【前端入口文件】Vue 3 应用程序主入口
 * 
 * 文件职责：
 * - 创建 Vue 应用实例
 * - 挂载应用到 DOM 节点
 * - 引入全局样式
 * 
 * 技术栈：
 * - Vue 3 (Composition API)
 * - Vite 构建工具
 * 
 * 执行流程：
 * 1. 导入 Vue 的 createApp 方法
 * 2. 导入全局样式文件
 * 3. 导入根组件 App.vue
 * 4. 创建应用实例并挂载到 #app 元素
 */
import { createApp } from 'vue'
import './style.css'
import App from './App.vue'

/**
 * 创建 Vue 应用实例并挂载到 DOM
 * 
 * createApp(App) 创建应用实例
 * .mount('#app') 将应用挂载到 index.html 中的 #app 元素
 */
createApp(App).mount('#app')

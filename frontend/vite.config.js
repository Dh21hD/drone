/**
 * 【Vite配置文件】无人机管理系统前端构建配置
 * 
 * 文件职责：
 * 1. 配置Vite构建工具
 * 2. 注册Vue插件
 * 3. 配置开发服务器（端口、代理等）
 * 
 * 技术栈：Vite 5.x + Vue 3
 * 
 * 配置说明：
 * - plugins: 注册Vite插件（Vue插件）
 * - server: 开发服务器配置
 *   - port: 开发服务器端口（默认5173）
 *   - proxy: 代理配置（解决跨域问题）
 */

// 导入Vite配置函数
import { defineConfig } from 'vite'
// 导入Vue插件
import vue from '@vitejs/plugin-vue'

/**
 * 导出Vite配置对象
 */
export default defineConfig({
  /**
   * 插件配置
   * 
   * 注册Vue插件，支持.vue文件的编译
   */
  plugins: [vue()],
  
  /**
   * 开发服务器配置
   */
  server: {
    /**
     * 开发服务器端口
     * 默认端口：5173
     */
    port: 5173,
    
    /**
     * 代理配置（解决跨域问题）
     * 
     * 将前端API请求代理到后端服务器
     * 
     * 配置说明：
     * - /api: 匹配的请求路径前缀
     * - target: 目标服务器地址（后端服务）
     * - changeOrigin: 是否改变请求源（用于解决跨域）
     * 
     * 示例：
     * 前端请求 /api/drones → 代理到 http://localhost:8081/api/drones
     */
    proxy: {
      '/api': {
        target: 'http://localhost:8081',
        changeOrigin: true
      }
    }
  }
})
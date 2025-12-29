import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import axios from 'axios'
import { ElMessage } from 'element-plus'

// 暂时恢复控制台日志功能，以便调试警告
// 重写console方法，禁用所有日志输出
const originalLog = console.log
const originalError = console.error
const originalWarn = console.warn
const originalInfo = console.info

// 暂时启用控制台日志输出用于调试
// console.log = function(...args) {}
// console.error = function(...args) {}
// console.warn = function(...args) {}
// console.info = function(...args) {}
// console.debug = function(...args) {}
// console.trace = function(...args) {}

// 如果需要恢复原始日志功能，可以使用以下方法
window.restoreConsole = function() {
  console.log = originalLog
  console.error = originalError
  console.warn = originalWarn
  console.info = originalInfo
}

const app = createApp(App)

// 配置axios
axios.defaults.baseURL = '/api'

// 请求拦截器，添加token到请求头
axios.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = token
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
axios.interceptors.response.use(
  response => {
    let data = response.data
    // 根据后端返回的code字段添加success字段
    if (data) {
      // 假设code为0表示成功
      data.success = data.code === 0
      
      // 对于登录接口的特殊处理
      if (response.config.url === '/player/login' && data.success) {
        // 由于后端没有返回token，我们可以使用用户ID作为临时token
        const userInfo = data.data
        if (userInfo && userInfo.player_id) {
          // 添加token字段到响应中
          data.token = userInfo.player_id.toString()
        }
      }
      
      // 如果是未登录或token失效，清除token并跳转到登录页面
      if (!data.success && data.code === 40100) {
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        router.push('/login')
      }
    }
    return data
  },
  error => {
    // 过滤掉请求中断的错误 (net::ERR_ABORTED)
    if (error.message === '请求已取消') {
      // 请求被主动取消，不显示错误信息
      return Promise.resolve(null)
    }
    
    // 过滤掉网络错误（包括ERR_ABORTED）
    if (!error.response) {
      // 网络错误，不显示错误信息
      return Promise.resolve(null)
    }
    
    // 其他错误正常处理
    ElMessage.error(error.response.data.message || '请求失败')
    // 如果是HTTP 401状态码，清除token并跳转到登录页面
    if (error.response.status === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      router.push('/login')
    }
    return Promise.reject(error)
  }
)

app.config.globalProperties.$http = axios
app.config.globalProperties.$message = ElMessage

app.use(router)
app.use(ElementPlus)
app.mount('#app')
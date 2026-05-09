import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'

const request = axios.create({
  baseURL: '',
  timeout: 10000
})

request.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

request.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code && res.code !== 200) {
      ElMessage.error(res.message || '请求失败')
      if (res.code === 401) {
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        router.push('/login')
      }
      return Promise.reject(new Error(res.message || 'Error'))
    }
    return res
  },
  error => {
    ElMessage.error(error.message || '网络错误')
    return Promise.reject(error)
  }
)

export const fixImageUrl = (url) => {
  if (!url) return url
  if (url.startsWith('/api/file/') || url.startsWith('/upload/')) return url
  if (url.startsWith('https://placehold.co')) return url
  const ngrokBase = 'https://preschool-moving-doorman.ngrok-free.dev'
  if (url.startsWith(ngrokBase)) {
    let path = url.substring(ngrokBase.length)
    path = path.split('?')[0]
    return path
  }
  if (url.startsWith('http://localhost:8080')) return url.replace('http://localhost:8080', '').split('?')[0]
  if (url.startsWith('http://127.0.0.1:8080')) return url.replace('http://127.0.0.1:8080', '').split('?')[0]
  const minioPrefixes = [
    'http://127.0.0.1:9000/campus-second-hand-trading/',
    'http://localhost:9000/campus-second-hand-trading/',
    'http://39.104.19.172:9000/campus-second-hand-trading/'
  ]
  for (const prefix of minioPrefixes) {
    if (url.startsWith(prefix)) {
      return '/api/file/' + url.substring(prefix.length)
    }
  }
  if (url.startsWith('http://') || url.startsWith('https://')) return url
  return '/api/file/' + url
}

export default request

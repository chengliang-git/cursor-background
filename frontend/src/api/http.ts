import axios from 'axios'

const http = axios.create({
  baseURL: '/api'
})

http.interceptors.response.use(
  (res) => res,
  (err) => {
    const msg = err?.response?.data?.message || err.message || '请求失败'
    console.error(msg)
    return Promise.reject(err)
  }
)

export default http


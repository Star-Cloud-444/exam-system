import axios from 'axios'

export const client = axios.create({
  baseURL: 'http://localhost:8081', // 开发环境代理到 SpringBoot 后端
  timeout: 5000,
})

client.interceptors.response.use(
  response => response,
  error => {
    const data = error.response?.data
    const message =
      data?.message ||
      data?.msg ||
      data?.error ||
      error.message ||
      '请求失败'

    return Promise.reject(new Error(message))
  }
)

export function login(data) {
  return client.post('/login', data)
}

export function register(data) {
  return client.post('/register', data)
}

export function getBanks(params) {
  return client.get('/banks', { params })
}

export function getBankPage(params) {
  return client.get('/questionBank/page', { params })
}

export function addBank(data) {
  return client.post('/questionBank/add', data)
}

export function updateBank(data) {
  return client.put('/questionBank/update', data)
}

export function deleteBank(bankId) {
  return client.delete(`/questionBank/delete/${bankId}`)
}

export function getUserPage(params) {
  return client.get('/user/page', { params })
}

export function addUser(data) {
  return client.post('/user/add', data)
}

export function updateUser(data) {
  return client.put('/user/update', data)
}

export function deleteUser(id) {
  return client.get(`/user/delete/${id}`)
}

export function updateQuestion(data) {
  return client.put('/question/update', data)
}

export function deleteQuestion(id) {
  return client.get(`/question/delete/${id}`)
}

export function getTest() {
  return client.get('/test')
}

export default {
  login,
  register,
  getBanks,
  getBankPage,
  getUserPage,
  getTest,
}

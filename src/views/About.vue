<template>
  <div>
    <el-button type="primary" @click="fetchTest">调用测试接口</el-button>
    <p v-if="responseData">接口返回：{{ responseData }}</p>
    <p v-else-if="errorMsg" style="color:red">{{ errorMsg }}</p>
  </div>
</template>

<script>
import { getTest } from '@/api'

export default {
  data() {
    return {
      responseData: '',
      errorMsg: ''
    }
  },
  methods: {
    fetchTest() {
      // 后端地址：http://localhost:8081/test（后端端口 8081）
      getTest()
        .then(res => {
          // res.data 就是后端返回的字符串 "测试接口获取成功"
          this.responseData = res.data
          this.errorMsg = ''
        })
        .catch(err => {
          console.error('请求失败', err)
          this.errorMsg = err.message || '请求失败'
          this.responseData = ''
        })
    }
  }
}
</script>

<style scoped>
/* 可根据需要添加样式 */
</style>
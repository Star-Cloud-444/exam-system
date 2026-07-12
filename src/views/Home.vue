<template>
  <div style="padding: 40px;">
    <el-card>
      <h2>欢迎来到在线考试系统首页</h2>
      <div style="margin: 20px 0;">
        <!-- 声明式路由跳转 -->
        <router-link to="/user">
          <el-button type="primary" style="margin-right: 15px;">用户管理</el-button>
        </router-link>
        <router-link to="/question">
          <el-button type="success" style="margin-right: 15px;">题库管理</el-button>
        </router-link>
        <el-button type="danger" @click="logout">退出登录</el-button>
      </div>
      <p>当前登录Token：{{ token }}</p>
    </el-card>
  </div>
</template>
<script>
export default {
data() {
return {
token: localStorage.getItem('token')
}
},
methods: {
logout() {
this.$confirm('确定退出登录吗？', '提示', { type: 'warning' }).then(() => {
localStorage.removeItem('token')
this.$message.success('已退出登录')
// 跳转回登录页
this.$router.push('/login')
})
}
}
}
</script>
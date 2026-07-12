<template>
  <div class="login-wrap">
    <el-card class="login-box">
      <h2 class="title">在线考试系统登录</h2>
      <el-form ref="loginForm" :model="loginForm" :rules="loginRules" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="loginForm.username" placeholder="请输入用户名" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="loginForm.password" show-password placeholder="请输入密码" prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <el-form-item>
          <div class="btn-group">
            <el-button type="primary" class="login-btn" @click="login" :loading="loading">登录</el-button>
            <router-link to="/register">
              <el-button type="default" class="register-btn">注册</el-button>
            </router-link>
          </div>
        </el-form-item>
      </el-form>
      <p style="text-align:center;color:#999;margin-top:10px">测试账号：admin  密码：123456</p>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Login',
  data() {
    return {
      loading: false,
      loginForm: { username: '', password: '' },
      loginRules: {
        username: [{ required: true, message: '用户名不能为空', trigger: 'blur' }],
        password: [{ required: true, message: '密码不能为空', trigger: 'blur' }]
      }
    }
  },
  methods: {
    login() {
      this.$refs.loginForm.validate(valid => {
        if (!valid) return
        this.loading = true
        setTimeout(() => {
          if (this.loginForm.username === 'admin' && this.loginForm.password === '123456') {
            localStorage.setItem('token', 'mock_token_' + Date.now())
            this.$message.success('登录成功')
            this.$router.push('/user')
          } else {
            this.$message.error('账号密码错误')
          }
          this.loading = false
        }, 1000)
      })
    },
    register() {
      this.$message.info('注册功能暂未开放')
    }
  }
}
</script>

<style scoped>
.login-wrap {
  width:100%;
  height:100vh;
  background-image: url('../assets/origin.png');
  background-size: cover; 
  display:flex;
  justify-content:center;
  align-items:center;
}
.login-box { width:420px;padding:30px; }
.title { text-align:center;margin-bottom:30px; }
.btn-group {
  display: flex;
  gap: 12px;
  justify-content: space-between;
}
.login-btn,
.register-btn {
  flex: 1;
  min-width: 140px;
  border-radius: 8px;
}
</style>





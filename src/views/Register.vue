<template>
  <div class="login-wrap">
    <el-card class="login-box">
      <h2 class="title">注册新账号</h2>
      <el-form ref="registerForm" :model="registerForm" :rules="registerRules" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="registerForm.password" show-password placeholder="请输入密码" prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input type="password" v-model="registerForm.confirmPassword" show-password placeholder="请再次输入密码" prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" @click="register" :loading="loading">注册</el-button>
        </el-form-item>
      </el-form>
      <p class="hint-text">已拥有账号？<router-link to="/login">去登录</router-link></p>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Register',
  data() {
    return {
      loading: false,
      registerForm: {
        username: '',
        password: '',
        confirmPassword: ''
      },
      registerRules: {
        username: [{ required: true, message: '用户名不能为空', trigger: 'blur' }],
        password: [{ required: true, message: '密码不能为空', trigger: 'blur' }],
        confirmPassword: [
          { required: true, message: '请确认密码', trigger: 'blur' },
          { validator: this.validateConfirmPassword, trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    validateConfirmPassword(rule, value, callback) {
      if (!value) {
        callback(new Error('请确认密码'))
      } else if (value !== this.registerForm.password) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    },
    register() {
      this.$refs.registerForm.validate(valid => {
        if (!valid) return
        this.loading = true
        setTimeout(() => {
          localStorage.setItem('token', 'mock_token_' + Date.now())
          this.$message.success('注册成功，已自动登录')
          this.$router.push('/user')
          this.loading = false
        }, 1000)
      })
    }
  }
}
</script>

<style scoped>
.login-wrap {
  width: 100%;
  height: 100vh;
  background-image: url('../assets/origin.png');
  background-size: cover;
  display: flex;
  justify-content: center;
  align-items: center;
}

.login-box {
  width: 420px;
  padding: 30px;
}

.title {
  text-align: center;
  margin-bottom: 30px;
}

.login-btn {
  width: 100%;
}

.hint-text {
  text-align: center;
  margin-top: 16px;
  color: #999;
}

.hint-text a {
  color: #409eff;
}
</style>

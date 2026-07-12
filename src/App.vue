<template>
  <div id="app">
    <div id="nav">
      <router-link to="/Home">主页</router-link> |
      <router-link to="/about">测试接口</router-link> |
      <router-link to="/login">登录</router-link> |
      <router-link to="/user">用户管理</router-link> |
      <router-link to="/question">题目管理</router-link>|
      <router-link to="/bank">题库管理</router-link>
    </div>
    <router-view/>
  </div>
</template>

<style lang="scss">
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
}

#nav {
  padding: 20px;

  a {
    font-weight: bold;
    color: #2c3e50;

    &.router-link-exact-active {
      color: #42b983;
    }
  }
}
</style>

import Vue from 'vue'
import VueRouter from 'vue-router'
import Home from '../views/Home.vue'
import Login from '../views/Login.vue'
import User from '../views/User.vue'
import Question from '../views/Question.vue'
import Bank from '../views/Bank.vue'
import Register from '../views/Register.vue'
import About from '../views/About.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/Home',
    name: 'Home',
    component: Home
  }, 
  {
    path:'/login',
    name:'Login',
    component: Login
  },
  {
    path: '/user',
    name: 'User',
    component: User
  },
  {
    path: '/question',
    name: 'Question',
    component: Question
  },
  {
    path: '/register',
    name: 'Register',
    component: Register
  },
  {
    path: '/bank',
    name: 'Bank',
    component: Bank
  },
  {
    path: '/layout',
    component: () => import('../views/Layout.vue'),
    children: [
      {
        path: 'user',
        name: 'LayoutUser',
        component: User
      },
      {
        path: 'question',
        name: 'LayoutQuestion',
        component: Question
      }
    ]
  },
  {
    path: '/about',
    name: 'About',
    // route level code-splitting
    // this generates a separate chunk (about.[hash].js) for this route
    // which is lazy-loaded when the route is visited.
    component: About
  }
]

const router = new VueRouter({
  routes
})

router.beforeEach((to, from, next) => {
  // 从本地存储获取登录凭证 token
  const token = localStorage.getItem('token')

  // 情况1：去往登录页
  if (to.path === '/login') {
    // 如果已经登录，直接跳转到用户页
    if (token) {
      next('/user')
    } else {
      // 未登录，放行去登录页
      next()
    }
    return
  } else {
    token ? next() : next('/login') // 如果没有登录凭证，重定向到登录页
  }

  // 情况2：去往用户、题库等需要权限的页面
  // const authRequiredPaths = ['/user', '/question', '/layout', '/layout/user', '/layout/question']
  // const requiresAuth = authRequiredPaths.some(path => to.path.startsWith(path))

  // if (requiresAuth && !token) {
  //   next('/login')
  // } else {
  //   next()
  // }
})

export default router

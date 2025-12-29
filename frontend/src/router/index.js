import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue')
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    children: [
      {
        path: '/scripts',
        name: 'ScriptList',
        component: () => import('../views/ScriptList.vue')
      },
      {
        path: '/script/detail/:id',
        name: 'ScriptDetail',
        component: () => import('../views/ScriptDetail.vue')
      },
      {
        path: '/roles',
        name: 'RoleList',
        component: () => import('../views/RoleList.vue')
      },
      {
        path: '/role/detail/:id',
        name: 'RoleDetail',
        component: () => import('../views/RoleDetail.vue')
      },
      {
        path: '/game/sessions',
        name: 'GameSessionList',
        component: () => import('../views/GameSessionList.vue')
      },
      {
        path: '/game/session/detail/:id',
        name: 'GameSessionDetail',
        component: () => import('../views/GameSessionDetail.vue')
      },
      {
        path: '/game/session/create',
        name: 'GameSessionCreate',
        component: () => import('../views/GameSessionCreate.vue')
      },
      {
        path: '/game/session/edit/:id',
        name: 'GameSessionEdit',
        component: () => import('../views/GameSessionEdit.vue')
      },
      {
        path: '/clues',
        name: 'ClueList',
        component: () => import('../views/ClueList.vue')
      },
      {
        path: '/clue/detail/:id',
        name: 'ClueDetail',
        component: () => import('../views/ClueDetail.vue')
      },
      {
        path: '/user/info',
        name: 'UserInfo',
        component: () => import('../views/UserInfo.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  // 允许访问的公开页面
  const publicPaths = ['/login', '/register', '/scripts', '/script/detail', '/roles', '/role/detail', '/game/sessions', '/game/session/detail', '/game/session/edit', '/clues', '/clue/detail']
  
  // 检查当前路径是否在公开列表中
  const isPublic = publicPaths.some(path => to.path.startsWith(path))
  
  if (isPublic) {
    next()
  } else {
    token ? next() : next('/login')
  }
})

export default router
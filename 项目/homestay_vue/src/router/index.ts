import { createRouter, createWebHistory } from 'vue-router'


const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/', //访问地址
      name: 'Login', //路由名称
      // 对应的路由组件
      component: ()=> import('../views/login/index.vue')
    },
    {
      path:'/home',
      name: 'Home',
      component: ()=>import('../views/home/index.vue'),
    }
  ]
})

export default router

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
    },
    {
      //民宿详情  /detail/1
      path:'/detail/:id',
      name: 'Detail',
      component: ()=>import('../views/detail/index.vue'),
    }
  ]
})

export default router

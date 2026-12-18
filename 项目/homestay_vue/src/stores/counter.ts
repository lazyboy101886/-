import {ref, computed, reactive} from 'vue'
import { defineStore } from 'pinia'

export const useCounterStore = defineStore('counter', () => {
  //用于存储登录的用户信息
  //  const 常量
  let userInfo  = ref<any>({})

  return {  userInfo }
},{
    //开启持久化
    persist:true
})

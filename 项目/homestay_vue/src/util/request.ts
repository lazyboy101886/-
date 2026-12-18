import axios from 'axios'

export const request  = axios.create({
    //默认前缀地址
    baseURL: 'http://localhost:9000',
    //超时时间
    timeout: 50000,
})

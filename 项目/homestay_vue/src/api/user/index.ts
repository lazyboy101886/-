import {request} from "@/util/request";

//获取邮箱验证码
export const getEmailCode = (email:string)=>
    request({
        //请求地址  /comm/getCode?email=xxxx
        url: '/comm/getCode',
        method:'get',
        //params 设置？传参方式
        params:{
            email
        }
    })
//邮箱登录
export const emailLogin = (params:any)=>
    request({
        url: '/user/emailLogin',
        method:'get',
        //es6 属性名和属性值相同时 可只写一个
        //params:params
        params
    })

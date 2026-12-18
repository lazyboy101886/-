import {request} from "@/util/request";

export const selectList = (params:any)=>
    request({
        url:'/homestay/selectList',
        method:'get',
        params
    })

import {request} from "@/util/request";

export const selectList = (params:any)=>
    request({
        url:'/homestay/selectList',
        method:'get',
        params
    })

//民宿详情（含房型列表、剩余房间数）
export const selectDetail = (params:any)=>
    request({
        url:'/homestay/detail',
        method:'get',
        params
    })

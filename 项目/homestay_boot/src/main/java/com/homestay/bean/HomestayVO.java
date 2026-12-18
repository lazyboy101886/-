package com.homestay.bean;

import lombok.Data;

@Data
public class HomestayVO extends Homestay{
    //价格
    private Double price;

    //目的地
    private String destination;
    //入住时间
    private String checkInTime;
    //关键字
    private String keyword;
    //入住房间数
    private Integer rooms;

}

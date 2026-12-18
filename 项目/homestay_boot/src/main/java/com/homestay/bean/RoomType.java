package com.homestay.bean;

import lombok.Data;

/**
 * 房型信息
 */
@Data
public class RoomType {
    private Integer id;
    private Integer hid;
    private String name;          // 房型名称
    private String bed;           // 床型信息
    private Integer people;       // 可住人数
    private Integer smoke;        // 是否可吸烟 0-禁烟 1-可吸烟
    private Integer rooms;        // 房量
    private Double presentPrice;  // 现价
    private Double originalPrice; // 原价
    private Integer breakfast;    // 是否含早
    private String pic;           // 房型图片

    // 剩余房间数 = 房量 - 入住当天未取消订单占用数
    private Integer remain;
}

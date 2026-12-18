package com.homestay.bean;

import lombok.Data;

import java.util.List;

/**
 * 民宿详情：民宿基础信息 + 房型列表
 */
@Data
public class HomestayDetailVO extends Homestay {
    // 当前民宿下的所有房型（含剩余房间数）
    private List<RoomType> roomTypes;
}

package com.homestay.service;

import com.homestay.bean.HomestayDetailVO;
import com.homestay.bean.HomestayVO;
import com.homestay.bean.Page;

public interface HomestayService {
    Page<HomestayVO> selectList(Page<HomestayVO> page,HomestayVO  homestayVO);

    /**
     * 查询民宿详情及房型列表
     *
     * @param id          民宿id
     * @param checkInTime 入住日期，用于计算房型剩余房间数
     */
    HomestayDetailVO selectDetail(Integer id, String checkInTime);
}

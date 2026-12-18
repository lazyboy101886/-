package com.homestay.mapper;

import com.homestay.bean.Homestay;
import com.homestay.bean.HomestayVO;
import com.homestay.bean.RoomType;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface HomestayMapper {
    List<HomestayVO> selectList(HomestayVO homestayVO);

    /**
     * 查询民宿详情
     */
    Homestay selectDetail(@Param("id") Integer id);

    /**
     * 查询当前民宿下的房型，并计算指定入住日期的剩余房间数
     */
    List<RoomType> selectRoomTypeList(@Param("hid") Integer hid,
                                      @Param("checkInTime") String checkInTime);
}

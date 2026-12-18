package com.homestay.mapper;

import com.homestay.bean.Homestay;
import com.homestay.bean.HomestayVO;

import java.util.List;

public interface HomestayMapper {
    List<HomestayVO> selectList(HomestayVO homestayVO);
}

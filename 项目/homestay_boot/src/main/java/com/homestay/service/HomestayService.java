package com.homestay.service;

import com.homestay.bean.HomestayVO;
import com.homestay.bean.Page;

import java.util.List;

public interface HomestayService {
    Page<HomestayVO> selectList(Page<HomestayVO> page,HomestayVO  homestayVO);
}

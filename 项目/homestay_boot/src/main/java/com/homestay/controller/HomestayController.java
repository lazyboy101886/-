package com.homestay.controller;

import com.homestay.bean.HomestayVO;
import com.homestay.bean.Page;
import com.homestay.bean.ResultVO;
import com.homestay.service.HomestayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/homestay")
@CrossOrigin
public class HomestayController {
    @Autowired
    HomestayService homestayService;

    @GetMapping("/selectList")
    public ResultVO selectList(Page<HomestayVO> page,HomestayVO homestayVO){
        Page<HomestayVO> data = homestayService.selectList(page, homestayVO);
        return ResultVO.success(data);
    }

}

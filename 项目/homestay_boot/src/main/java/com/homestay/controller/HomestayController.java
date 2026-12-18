package com.homestay.controller;

import com.homestay.bean.HomestayDetailVO;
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

    /**
     * 民宿详情
     *
     * @param id          民宿id
     * @param checkInTime 入住日期（不传时按今天计算剩余房间数）
     */
    @GetMapping("/detail")
    public ResultVO detail(Integer id, String checkInTime){
        if(id == null){
            return ResultVO.failed("民宿id不能为空！");
        }
        //未选择入住日期时，默认按今天计算房型剩余房间数
        if(checkInTime == null || checkInTime.trim().equals("")){
            checkInTime = java.time.LocalDate.now().toString();
        }
        HomestayDetailVO detail = homestayService.selectDetail(id, checkInTime);
        if(detail == null){
            return ResultVO.failed("民宿不存在或已下线！");
        }
        return ResultVO.success(detail);
    }

}

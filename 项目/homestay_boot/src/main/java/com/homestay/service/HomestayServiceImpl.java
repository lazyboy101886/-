package com.homestay.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.homestay.bean.Homestay;
import com.homestay.bean.HomestayDetailVO;
import com.homestay.bean.HomestayVO;
import com.homestay.bean.Page;
import com.homestay.mapper.HomestayMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomestayServiceImpl implements HomestayService {

    @Autowired
    private HomestayMapper mapper;

    @Override
    public Page<HomestayVO> selectList(Page<HomestayVO> page, HomestayVO homestayVO) {
        //给分页插件赋值当前页 和 每页记录数
        PageHelper.startPage(page.getPageNum(),page.getPageSize());
        List<HomestayVO> list = mapper.selectList(homestayVO);
        //用来获取分页信息  总记录数
        PageInfo<HomestayVO> info = new PageInfo<>(list);
        page.setRows(list);
        page.setTotal(info.getTotal());
        return page;
    }

    @Override
    public HomestayDetailVO selectDetail(Integer id, String checkInTime) {
        Homestay homestay = mapper.selectDetail(id);
        if (homestay == null) {
            return null;
        }
        HomestayDetailVO detailVO = new HomestayDetailVO();
        //把民宿基础属性拷贝到详情VO中
        BeanUtils.copyProperties(homestay, detailVO);
        //查询房型列表（带剩余房间数）
        detailVO.setRoomTypes(mapper.selectRoomTypeList(id, checkInTime));
        return detailVO;
    }
}

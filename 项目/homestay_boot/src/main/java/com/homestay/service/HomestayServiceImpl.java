package com.homestay.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.homestay.bean.HomestayVO;
import com.homestay.bean.Page;
import com.homestay.mapper.HomestayMapper;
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
}

package com.homestay.service;

import com.homestay.bean.User;
import com.homestay.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service //和@Controller 差不多 实例化对象
public class UserServiceImpl implements UserService{

    @Autowired
    private UserMapper mapper;

    @Override
    public User selectByEmail(String email) {
        return mapper.selectByEmail(email);
    }
}

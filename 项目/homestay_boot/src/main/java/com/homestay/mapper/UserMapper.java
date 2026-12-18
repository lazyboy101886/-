package com.homestay.mapper;

import com.homestay.bean.User;

public interface UserMapper {
    User selectByEmail(String email);
}

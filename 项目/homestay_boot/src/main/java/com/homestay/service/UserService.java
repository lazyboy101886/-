package com.homestay.service;

import com.homestay.bean.User;

public interface UserService {
    User selectByEmail(String email);
}

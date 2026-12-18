package com.homestay.bean;

import lombok.Data;

import java.util.Date;

@Data  //自动生成setter getter 方法
public class User {
    private Integer id;
    private String username;
    private String password;
    private String nickname;
    private String email;
    private String phone;
    private Integer gender;
}

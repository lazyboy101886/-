package com.homestay;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/* 设置当前为启动类 */
@SpringBootApplication
@MapperScan("com.homestay.mapper")
public class RunApp {

    public static void main(String[] args) {
        SpringApplication.run(RunApp.class,args);
    }
}

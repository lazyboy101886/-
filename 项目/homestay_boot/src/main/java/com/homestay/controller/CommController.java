package com.homestay.controller;


import com.google.code.kaptcha.Producer;
import com.homestay.bean.ResultVO;
import com.homestay.util.EmailUtil;
import com.homestay.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

//    json  {"key":"value","key":100}
@RestController //@Controller 实例化对象 @ResponseBody 设置返回的数据格式为JSON格式
@RequestMapping("/comm")  //设置映射地址 访问地址
@CrossOrigin //解决跨域问题
 /*
 *   协议 + ip或域名 + 端口号
 *   http://localhost:5173 前端
 *   http://localhost:9000 后台
 * */
public class CommController {

    @Autowired //自动注入   自动赋值
    private EmailUtil emailUtil;

    @Autowired
    private Producer producer;

    @Autowired
    private RedisUtil redisUtil;

    @GetMapping("/getCode")
    public ResultVO getCode(String email) {
        //1.生成验证码
        String code = producer.createText();
        //2.生成唯一标识
        String uuid = UUID.randomUUID().toString().replaceAll("-","");
        //3.发送邮件
        emailUtil.sendMessageToEmail(code, email);
        //4.把正确的验证码存储到redis 中             有效时间 单位秒
        redisUtil.hset("email:code",uuid,code,120);

        return  ResultVO.success(uuid);
    }

    @GetMapping("/test")
    public String test(String email){
        emailUtil.test("",email);
        return "success";
    }

}

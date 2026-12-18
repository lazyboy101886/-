package com.homestay.controller;

import com.homestay.bean.EmailUser;
import com.homestay.bean.ResultVO;
import com.homestay.bean.User;
import com.homestay.service.UserService;
import com.homestay.util.RedisUtil;
import com.mysql.cj.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private RedisUtil redisUtil;

    @GetMapping("/emailLogin")
    public ResultVO emailLogin(EmailUser emailUser) {
        //1.校验验证码是否正确
        ResultVO resultVO = validateEmailCode(emailUser.getCode(), emailUser.getUuid());
        if(resultVO.getCode()!=200)
            return resultVO;
        //通过邮箱号获取用户信息
        User user  = service.selectByEmail(emailUser.getEmail());
        if(user!=null){
            user.setPassword(null);
            return ResultVO.success(user);
        }
        return ResultVO.failed("当前邮箱号并绑定用户，请先取绑定用户！");

    }
    /**
     *  校验邮箱验证码
     */
    public ResultVO validateEmailCode(String code,String uuid){
        //1.校验验证码是否为空
        if(StringUtils.isNullOrEmpty(code)){
            return  ResultVO.failed("验证码必填！");
        }
        //2.判断唯一标识是否为空
        if(StringUtils.isNullOrEmpty(uuid)){
            return ResultVO.failed("未获取验证码！");
        }
        //获取redis中正确的验证码
        Object codeObj = redisUtil.hget("email:code",uuid);
        if(codeObj==null){
            return ResultVO.failed("验证码已失效！");
        }
        String codeStr = codeObj.toString();
        if(code.equals(codeStr)){
            return ResultVO.success();
        }
        return ResultVO.failed("验证码错误！");
    }


}

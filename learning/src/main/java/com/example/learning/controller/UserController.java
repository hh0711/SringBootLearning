package com.example.learning.controller;


import com.example.learning.pojo.User;
import com.example.learning.service.UserService;
import com.example.learning.utils.JwtUtil;
import com.example.learning.utils.Md5Util;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.learning.pojo.Result;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    ///用户注册
    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^\\S{5,16}$") String username,@Pattern(regexp = "^\\S{5,16}$")  String password) {
        if(username!=null&&password!=null&&username.length()>=5&&username.length()<=16&&password.length()>=6) {
            User u = userService.findByUserName(username);
            if (u != null) {
                return Result.error("用户名已被占用");
            } else {
                userService.register(username,password);
                return Result.success();
            }
        } else{
            return Result.error("用户名参数不合法");
        }
    }

    ///用户登录
    @PostMapping("/login")
    public Result<String> login(@Pattern(regexp = "^\\S{5,16}$") String username,@Pattern(regexp = "^\\S{5,16}$")  String password) {
        User u = userService.findByUserName(username);
        if (u == null) {
            return Result.error("用户名不存在");
        } else {
            if(Md5Util.getMD5String(password).equals(u.getPassword())) {
                //登录成功之后，生成令牌
                Map<String,Object> claims = new HashMap<>();
                claims.put("username",u.getUsername());
                claims.put("id",u.getId());
                String token = JwtUtil.genToken(claims);

                return Result.success("token");
            }
            return Result.error("用户名或密码错误");
        }
    }
}

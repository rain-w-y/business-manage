package com.ldxy.controller;
import com.ldxy.config.AppProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("user")
public class UserController {
    @Autowired
    AppProperties appProperties;
@RequestMapping("login")
    public String login(){
        return "欢迎大家访问本小站，小站版权情况："+appProperties;
    }
}

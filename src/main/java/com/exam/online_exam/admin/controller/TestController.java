package com.exam.online_exam.admin.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(originPatterns = "*", allowCredentials = "true")  // 解决跨域，允许所有源并携带凭证
public class TestController {
    @RequestMapping("/test")
    public String test() {
        return "测试接口获取成功";
    }
}
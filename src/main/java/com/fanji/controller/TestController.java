package com.fanji.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    // 测试接口：http://localhost:8080/api/hello
    @GetMapping("/hello")
    public String hello() {
        return "Spring Boot 手动搭建成功！";
    }

}

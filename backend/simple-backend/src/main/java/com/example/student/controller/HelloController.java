package com.example.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试控制器
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    /**
     * 测试接口
     * @return 测试字符串
     */
    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }
}

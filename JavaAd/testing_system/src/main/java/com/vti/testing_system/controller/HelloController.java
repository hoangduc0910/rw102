package com.vti.testing_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//Đánh dấu đây là class controller
public class HelloController {

    @GetMapping("Hello")
    public String hello(){
        return "hello world";
    }

}

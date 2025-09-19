package com.springboot.personalproject.hotel.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // khai bao cho spring day la 1 REST API
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Hello first project Spring boot";
    }
}

package com.telusko.docker.test;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class testcontroller {

    @RequestMapping("/")
    public String greet(){
        return "hello world";
    }
}

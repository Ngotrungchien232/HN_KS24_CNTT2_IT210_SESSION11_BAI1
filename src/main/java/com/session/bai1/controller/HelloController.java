package com.session.bai1.controller;




import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
@GetMapping("/")
    public String welcome(){
   // in ra thông báo là Hospital Web Service is ready on Embedded Tomcat!
    return "Hospital Web Service is ready on Embedded Tomcat!";
    }
}

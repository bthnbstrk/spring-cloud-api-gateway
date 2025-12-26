package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/module1")
public class Header1Controller {

    @GetMapping("/header1")
    public String getHeader(@RequestHeader("RequestHeader1") String header1){
        return "Header 1 " +header1;
    }
}
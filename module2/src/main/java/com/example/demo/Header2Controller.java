package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/module2")
public class Header2Controller {

    @GetMapping("/header2")
    public String getHeader(@RequestHeader("RequestHeader2") String header2) {
        return "Header 2 " + header2;
    }
}
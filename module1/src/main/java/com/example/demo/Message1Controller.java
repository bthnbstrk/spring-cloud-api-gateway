package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/module1")
public class Message1Controller {

    @GetMapping("/message1")
    public String getMessage(){
        return "Message 1";
    }
}

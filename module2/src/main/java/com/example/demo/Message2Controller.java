package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/module2")
public class Message2Controller {
    @GetMapping("/message2")
    public String getMessage(){
        return "Message 2";
    }
}

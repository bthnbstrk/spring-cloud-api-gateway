package com.example.client;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/client")
public class MessageClient {

    @GetMapping("/message1")
    public String getMessage1() {
        String uri = "http://localhost:8080/module1/message1";
        RestTemplate restTemplate = new RestTemplate();
        String output= restTemplate.getForObject(uri,String.class);
        return "Output: " + output;
    }

    @GetMapping("/message2")
    public String getMessage2() {
        String uri = "http://localhost:8080/module2/message2";
        RestTemplate restTemplate = new RestTemplate();
        String output= restTemplate.getForObject(uri,String.class);
        return "Output: " + output;
    }
}

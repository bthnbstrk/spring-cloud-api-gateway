package com.example.client;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/client")
public class HeaderClient {

    @GetMapping("/header1")
    public String getHeader1() {
        String uri = "http://localhost:8080/module1/header1";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(uri,
                HttpMethod.GET, HttpEntity.EMPTY,String.class);

        String output= response.getBody();
        String expectedHeader = response.getHeaders().getFirst("ResponseHeader1");
        return "Output: " + output + " - " + expectedHeader;
    }

    @GetMapping("/header2")
    public String getHeader2() {
        String uri = "http://localhost:8080/module2/header2";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.exchange(uri,
                HttpMethod.GET, HttpEntity.EMPTY,String.class);

        String output= response.getBody();
        String expectedHeader = response.getHeaders().getFirst("ResponseHeader2");
        return "Output: " + output + " - " + expectedHeader;
    }
}

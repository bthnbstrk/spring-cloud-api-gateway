package com.example.client;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/client")
public class CustomClient {

    @GetMapping("/disallowed")
    public String getDisallowed() {
        try {
            String uri = "http://localhost:8080/module2/message2";
            RestTemplate restTemplate = new RestTemplate();
            String output= restTemplate.getForObject(uri,String.class);
            return "Output: " + output;
        }catch (Exception e){
            e.getStackTrace();
            return "Hata: " + e.getMessage();
        }
    }

    @GetMapping("/allowed")
    public String getAllowed() {
        try {
            String uri = "http://localhost:8080/module2/message2";
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.add("MyHeader","token");
            HttpEntity<String> entity= new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(uri,
                    HttpMethod.GET, entity,String.class);

            String output= response.getBody();
            return "Output: " + output;
        }catch (Exception e){
            e.getStackTrace();
            return "Hata: " + e.getMessage();
        }
    }
}

package com.example.helm.controller;

import java.net.InetAddress;
import java.net.UnknownHostException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/app")
public class TestController {

    private final String nextUrl;
    private final String appName;
    private final RestClient restClient;

    public TestController(RestClient.Builder builder, @Value("${next_url:}") String nextUrl, @Value("${app_name:default-app-name}") String appName) {
        this.nextUrl = nextUrl;
        this.appName = appName;
        this.restClient = builder
                .baseUrl(nextUrl)
                .build();
    }


    @GetMapping("ping")
    public ResponseEntity<String> ping(){
        return ResponseEntity.ok("pong");
    }

    @GetMapping("/chain")
    public ResponseEntity<String> chain(){
        if (nextUrl == null || nextUrl.isBlank()) {
            String ans = appName + " -> " + "No next url found...";
            return ResponseEntity.ok(ans);
        }

        String response = restClient.get()
                .uri("/app/get-ip")
                .retrieve()
                .body(String.class);

        String ans = appName + " -> " + response;
        return ResponseEntity.ok(ans);
    }

    @GetMapping("/get-ip")
    public ResponseEntity<String> getIp(){
        return ResponseEntity.ok(appName);
    }

}

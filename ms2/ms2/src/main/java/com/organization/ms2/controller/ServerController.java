package com.organization.ms2.controller;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ServerController {
    @GetMapping
    public ResponseEntity<String> serverStatus() {
        return new ResponseEntity<>("MS2 Server is Live", HttpStatusCode.valueOf(200));
    }

    @GetMapping("/api")
    public ResponseEntity<String> serverApiStatus() {
        return new ResponseEntity<>("MS2 API Server Is live", HttpStatusCode.valueOf(200));
    }
}

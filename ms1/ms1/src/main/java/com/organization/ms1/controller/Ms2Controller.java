package com.organization.ms1.controller;

import com.organization.ms1.service.Ms2ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ms2")
public class Ms2Controller {
    @Autowired
     private Ms2ClientService ms2ClientService;

    @GetMapping
    public ResponseEntity<String> callMs2Api() {
        return ms2ClientService.callMs2Api();
    }
}

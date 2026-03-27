package com.organization.ms2.controller;

import com.organization.ms2.service.Ms1ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ms1")
public class Ms1Controller {

    @Autowired
    private Ms1ClientService ms1ClientService;

    @GetMapping
    public ResponseEntity<String> callMs2Api() {
        return ms1ClientService.callMs1Api();
    }
}
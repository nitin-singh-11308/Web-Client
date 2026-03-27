package com.organization.ms2.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class Ms1ClientService {
    private final WebClient webClient;
    private final String ms1Url;

    public Ms1ClientService(WebClient webClient, @Value("${microservice.ms1.url}") String ms1Url) {
        this.webClient = webClient;
        this.ms1Url = ms1Url;
    }

    public ResponseEntity<String> callMs1Api() {
        return webClient.get()
                .uri(ms1Url)
                .retrieve()
                .toEntity(String.class)
                .block();
    }

}
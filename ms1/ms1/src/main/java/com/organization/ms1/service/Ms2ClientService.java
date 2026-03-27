package com.organization.ms1.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class Ms2ClientService {
    private final WebClient webClient;
    private final String ms2Url;

    public Ms2ClientService(WebClient webClient, @Value("${microservice.ms2.url}") String ms2Url) {
        this.webClient = webClient;
        this.ms2Url=ms2Url;
    }

    public ResponseEntity<String> callMs2Api() {
        return webClient.get()
                .uri(ms2Url)
                .retrieve()
                .toEntity(String.class)
                .block();
    }

}

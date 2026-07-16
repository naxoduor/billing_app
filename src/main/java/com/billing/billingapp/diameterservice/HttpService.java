package com.billing.billingapp.diameterservice;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.client.RestTemplate;

public class HttpService {

    private final RestTemplate restTemplate =
            new RestTemplate();

    public SubscriberResponse sendRequest(
            SubscriberRequest request) {

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<SubscriberRequest> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<SubscriberResponse> response =
                restTemplate.exchange(
                        "http://localhost:8080/api/authorize",
                        HttpMethod.POST,
                        entity,
                        SubscriberResponse.class
                );

        return response.getBody();
    }
}
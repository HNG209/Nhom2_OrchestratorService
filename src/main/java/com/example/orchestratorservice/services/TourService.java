package com.example.orchestratorservice.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@AllArgsConstructor
public class TourService {
    private final RestTemplate restTemplate;
}

package com.example.orchestratorservice.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TourCreateRequest {
    private String name;
    private Double price;
    private String description;
    private int availableSlots;
}
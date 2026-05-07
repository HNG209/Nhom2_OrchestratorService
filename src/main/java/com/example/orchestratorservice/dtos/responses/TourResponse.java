package com.example.orchestratorservice.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TourResponse {
    private Long tourId;
    private String tourName;
    private Double price;
    private String status;
    private  int availableSlots;
}
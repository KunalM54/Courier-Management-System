package com.example.couriermanagementsystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AgentParcelResponse {
    private Long parcelId;
    private String parcelName;
    private double weight;
    private String status;

    private Long orderId;
    private String pickupCity;
    private String dropCity;

}

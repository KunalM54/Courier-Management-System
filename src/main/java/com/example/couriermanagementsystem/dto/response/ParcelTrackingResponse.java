package com.example.couriermanagementsystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ParcelTrackingResponse {
    private String parcelName;
    private double weight;
    private String status;
}

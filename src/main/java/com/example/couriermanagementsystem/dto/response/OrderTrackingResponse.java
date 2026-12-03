package com.example.couriermanagementsystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class OrderTrackingResponse {
    private Long orderId;
    private String status;

    private String pickupAddress;
    private String pickupCity;
    private String pickupPincode;

    private String dropAddress;
    private String dropCity;
    private String dropPincode;

    private List<ParcelTrackingResponse> parcels;
}

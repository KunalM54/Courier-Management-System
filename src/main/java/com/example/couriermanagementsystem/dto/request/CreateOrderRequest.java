package com.example.couriermanagementsystem.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateOrderRequest {
    private String pickupAddress;
    private String pickupCity;
    private String pickupPincode;

    private String dropAddress;
    private String dropCity;
    private String dropPincode;

    private List<ParcelRequest> parcels;
}

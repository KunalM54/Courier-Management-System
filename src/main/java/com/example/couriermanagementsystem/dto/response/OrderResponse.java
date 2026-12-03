package com.example.couriermanagementsystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class OrderResponse {
    private Long orderId;
    private String status;
    private int totalParcels;
}

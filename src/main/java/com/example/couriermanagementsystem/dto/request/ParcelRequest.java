package com.example.couriermanagementsystem.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParcelRequest {
    private String parcelName;
    private double weight;
}

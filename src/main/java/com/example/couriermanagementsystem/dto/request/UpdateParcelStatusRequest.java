package com.example.couriermanagementsystem.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateParcelStatusRequest {
    private Long parcelId;
    private String status;
}

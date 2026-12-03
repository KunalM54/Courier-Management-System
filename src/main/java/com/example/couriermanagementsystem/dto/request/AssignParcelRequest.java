package com.example.couriermanagementsystem.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignParcelRequest {
    private Long parcelId;
    private Long agentId;
}

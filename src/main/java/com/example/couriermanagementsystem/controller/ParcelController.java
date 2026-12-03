package com.example.couriermanagementsystem.controller;

import com.example.couriermanagementsystem.dto.response.ApiResponse;
import com.example.couriermanagementsystem.dto.response.ParcelResponse;
import com.example.couriermanagementsystem.service.ParcelService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/parcels")
public class ParcelController{
    private final ParcelService parcelService;

    public ParcelController(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<ApiResponse<List<ParcelResponse>>> getAllParcels() {

        List<ParcelResponse> parcels = parcelService.getAllParcels();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Parcels fetched successfully", parcels)
        );
    }
}

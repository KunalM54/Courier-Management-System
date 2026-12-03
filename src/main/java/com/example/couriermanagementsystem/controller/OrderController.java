package com.example.couriermanagementsystem.controller;

import com.example.couriermanagementsystem.dto.request.CreateOrderRequest;
import com.example.couriermanagementsystem.dto.response.ApiResponse;
import com.example.couriermanagementsystem.dto.response.OrderResponse;
import com.example.couriermanagementsystem.dto.response.OrderTrackingResponse;
import com.example.couriermanagementsystem.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(
            @RequestBody CreateOrderRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        OrderResponse response = orderService.createOrder(request, email);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Order created successfully", response)
        );
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<ApiResponse<OrderTrackingResponse>> trackOrder(
            @PathVariable Long orderId,
            Authentication authentication) {

        String email = authentication.getName();

        OrderTrackingResponse response =
                orderService.trackOrder(orderId, email);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Order fetched successfully", response)
        );
    }

}

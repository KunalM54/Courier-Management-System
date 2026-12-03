package com.example.couriermanagementsystem.controller;

import com.example.couriermanagementsystem.dto.request.LoginRequest;
import com.example.couriermanagementsystem.dto.request.RegisterRequest;
import com.example.couriermanagementsystem.dto.response.ApiResponse;
import com.example.couriermanagementsystem.dto.response.AuthResponse;
import com.example.couriermanagementsystem.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(
            @RequestBody RegisterRequest request) {

        String message = authService.register(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, message, null)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login successful", response)
        );
    }
}

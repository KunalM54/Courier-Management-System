package com.example.couriermanagementsystem.controller;

import com.example.couriermanagementsystem.dto.request.CreateUserRequest;
import com.example.couriermanagementsystem.dto.response.ApiResponse;
import com.example.couriermanagementsystem.dto.response.UserResponse;
import com.example.couriermanagementsystem.entity.User;
import com.example.couriermanagementsystem.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }


    @PostMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> createUser(
            @RequestBody CreateUserRequest request) {

        adminService.createUser(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "User created successfully", null)
        );
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {

        List<UserResponse> users = adminService.getAllUsers();
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Users fetched successfully", users)
        );
    }
}

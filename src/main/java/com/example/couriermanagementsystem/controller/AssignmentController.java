package com.example.couriermanagementsystem.controller;

import com.example.couriermanagementsystem.dto.request.AssignParcelRequest;
import com.example.couriermanagementsystem.dto.response.ApiResponse;
import com.example.couriermanagementsystem.service.AssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<ApiResponse<String>> assignParcel(
            @RequestBody AssignParcelRequest request) {

        assignmentService.assignParcel(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Parcel assigned successfully", null)
        );
    }

    @PostMapping("/bulk")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<ApiResponse<String>> bulkAssign(
            @RequestBody List<AssignParcelRequest> requests) {

        assignmentService.bulkAssign(requests);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Bulk assignment started", null)
        );
    }
}

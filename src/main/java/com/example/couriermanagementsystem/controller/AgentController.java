package com.example.couriermanagementsystem.controller;

import com.example.couriermanagementsystem.dto.request.UpdateParcelStatusRequest;
import com.example.couriermanagementsystem.dto.response.AgentParcelResponse;
import com.example.couriermanagementsystem.dto.response.ApiResponse;
import com.example.couriermanagementsystem.service.AgentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agent")
public class AgentController {
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @GetMapping("/parcels")
    @PreAuthorize("hasRole('AGENT')")
    public ResponseEntity<ApiResponse<List<AgentParcelResponse>>> getMyParcels(
            Authentication authentication) {

        String email = authentication.getName();

        List<AgentParcelResponse> data = agentService.getMyParcels(email);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Parcels fetched", data)
        );
    }

    @PutMapping("/status")
    @PreAuthorize("hasRole('AGENT')")
    public ResponseEntity<ApiResponse<String>> updateStatus(
            @RequestBody UpdateParcelStatusRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        agentService.updateStatus(request, email);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Status updated", null)
        );
    }
}

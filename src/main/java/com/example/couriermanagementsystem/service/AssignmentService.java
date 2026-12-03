package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.dto.request.AssignParcelRequest;
import com.example.couriermanagementsystem.entity.DeliveryAssignment;
import com.example.couriermanagementsystem.entity.Order;
import com.example.couriermanagementsystem.entity.Parcel;
import com.example.couriermanagementsystem.entity.User;
import com.example.couriermanagementsystem.enums.AssignmentStatus;
import com.example.couriermanagementsystem.enums.OrderStatus;
import com.example.couriermanagementsystem.enums.ParcelStatus;
import com.example.couriermanagementsystem.enums.UserRole;
import com.example.couriermanagementsystem.repository.DeliveryAssignmentRepository;
import com.example.couriermanagementsystem.repository.ParcelRepository;
import com.example.couriermanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class AssignmentService {

    private final DeliveryAssignmentRepository assignmentRepository;
    private final ParcelRepository parcelRepository;
    private final UserRepository userRepository;

    public AssignmentService(DeliveryAssignmentRepository assignmentRepository,
                             ParcelRepository parcelRepository,
                             UserRepository userRepository) {
        this.assignmentRepository = assignmentRepository;
        this.parcelRepository = parcelRepository;
        this.userRepository = userRepository;
    }

    public void assignParcel(AssignParcelRequest request) {

        Parcel parcel = parcelRepository.findById(request.getParcelId())
                .orElseThrow(() -> new RuntimeException("Parcel not found"));

        if (assignmentRepository.existsByParcelId(parcel.getId())) {
            throw new RuntimeException("Parcel already assigned");
        }

        User agent = userRepository.findById(request.getAgentId())
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        if (agent.getRole() != UserRole.AGENT) {
            throw new RuntimeException("User is not an agent");
        }

        DeliveryAssignment assignment = new DeliveryAssignment();
        assignment.setParcel(parcel);
        assignment.setDeliveryAgent(agent);
        assignment.setStatus(AssignmentStatus.ASSIGNED);

        assignmentRepository.save(assignment);

        parcel.setStatus(ParcelStatus.ASSIGNED);

        Order order = parcel.getOrder();
        if (order.getStatus() == OrderStatus.CREATED) {
            order.setStatus(OrderStatus.IN_PROGRESS);
        }

        parcelRepository.save(parcel);
    }

    public void bulkAssign(List<AssignParcelRequest> requests) {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (AssignParcelRequest req : requests) {
            executor.submit(() -> {
                try {
                    assignParcel(req); // reuse your existing logic
                } catch (Exception e) {
                    System.out.println("Error assigning parcel: " + e.getMessage());
                }
            });
        }

        executor.shutdown();
    }
}

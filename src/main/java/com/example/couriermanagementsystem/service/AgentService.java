package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.dto.request.UpdateParcelStatusRequest;
import com.example.couriermanagementsystem.dto.response.AgentParcelResponse;
import com.example.couriermanagementsystem.entity.DeliveryAssignment;
import com.example.couriermanagementsystem.entity.Parcel;
import com.example.couriermanagementsystem.entity.User;
import com.example.couriermanagementsystem.enums.AssignmentStatus;
import com.example.couriermanagementsystem.enums.ParcelStatus;
import com.example.couriermanagementsystem.repository.DeliveryAssignmentRepository;
import com.example.couriermanagementsystem.repository.ParcelRepository;
import com.example.couriermanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService {
    private final DeliveryAssignmentRepository assignmentRepository;
    private final ParcelRepository parcelRepository;
    private final UserRepository userRepository;

    public AgentService(DeliveryAssignmentRepository assignmentRepository,
                        ParcelRepository parcelRepository,
                        UserRepository userRepository) {
        this.assignmentRepository = assignmentRepository;
        this.parcelRepository = parcelRepository;
        this.userRepository = userRepository;
    }


    public List<AgentParcelResponse> getMyParcels(String email) {

        User agent = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        List<DeliveryAssignment> assignments =
                assignmentRepository.findByDeliveryAgentId(agent.getId());

        return assignments.stream().map(a -> {
            Parcel p = a.getParcel();

            return new AgentParcelResponse(
                    p.getId(),
                    p.getParcelName(),
                    p.getWeight(),
                    p.getStatus().name(),
                    p.getOrder().getId(),
                    p.getOrder().getPickupLocation().getCity(),
                    p.getOrder().getDropLocation().getCity()
            );
        }).toList();
    }

    public void updateStatus(UpdateParcelStatusRequest request, String email) {

        User agent = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        DeliveryAssignment assignment = assignmentRepository
                .findByParcelId(request.getParcelId())
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        if (!assignment.getDeliveryAgent().getId().equals(agent.getId())) {
            throw new RuntimeException("Not your parcel");
        }

        Parcel parcel = assignment.getParcel();

        ParcelStatus status;
        try {
            status = ParcelStatus.valueOf(request.getStatus().toUpperCase());
        } catch (Exception e) {
            throw new RuntimeException("Invalid status");
        }

        if (status == ParcelStatus.IN_TRANSIT) {
            parcel.setStatus(ParcelStatus.IN_TRANSIT);
            assignment.setStatus(AssignmentStatus.IN_PROGRESS);
        } else if (status == ParcelStatus.DELIVERED) {
            parcel.setStatus(ParcelStatus.DELIVERED);
            assignment.setStatus(AssignmentStatus.COMPLETED);
        } else {
            throw new RuntimeException("Invalid status transition");
        }

        parcelRepository.save(parcel);
        assignmentRepository.save(assignment);
    }
}

package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.dto.response.ParcelResponse;
import com.example.couriermanagementsystem.entity.Parcel;
import com.example.couriermanagementsystem.repository.ParcelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParcelService {
    private final ParcelRepository parcelRepository;

    public ParcelService(ParcelRepository parcelRepository) {
        this.parcelRepository = parcelRepository;
    }

    public List<ParcelResponse> getAllParcels() {

        List<Parcel> parcels = parcelRepository.findAll();

        return parcels.stream().map(parcel -> {

            String agentName = null;

            if (parcel.getAssignments() != null && !parcel.getAssignments().isEmpty()) {
                agentName = parcel.getAssignments().get(0)
                        .getDeliveryAgent()
                        .getName();
            }

            return new ParcelResponse(
                    parcel.getId(),
                    parcel.getParcelName(),
                    parcel.getWeight(),
                    parcel.getStatus().name(),
                    parcel.getOrder().getId(),
                    parcel.getOrder().getPickupLocation().getCity(),
                    parcel.getOrder().getDropLocation().getCity(),
                    agentName
            );

        }).toList();
    }
}

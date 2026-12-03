package com.example.couriermanagementsystem.repository;

import com.example.couriermanagementsystem.entity.DeliveryAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryAssignmentRepository extends JpaRepository<DeliveryAssignment, Long> {

    boolean existsByParcelId(Long parcelId);

    List<DeliveryAssignment> findByDeliveryAgentId(Long agentId);

    Optional<DeliveryAssignment> findByParcelId(Long parcelId);
}
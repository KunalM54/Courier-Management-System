package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.entity.Order;
import com.example.couriermanagementsystem.enums.OrderStatus;
import com.example.couriermanagementsystem.enums.ParcelStatus;
import com.example.couriermanagementsystem.repository.OrderRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeliveryScheduler {
    private final OrderRepository orderRepository;

    public DeliveryScheduler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Scheduled(fixedRate = 10000)
    @Transactional
    public void checkOrders() {

        List<Order> orders = orderRepository.findAll();

        for (Order order : orders) {

            if (order.getStatus() == OrderStatus.COMPLETED) continue;

            var parcels = order.getParcels();

            boolean anyInTransit = parcels.stream()
                    .anyMatch(p -> p.getStatus() == ParcelStatus.IN_TRANSIT);

            boolean allDelivered = parcels.stream()
                    .allMatch(p -> p.getStatus() == ParcelStatus.DELIVERED);

            if (anyInTransit && order.getStatus() == OrderStatus.CREATED) {
                order.setStatus(OrderStatus.IN_PROGRESS);
            }

            if (allDelivered) {
                order.setStatus(OrderStatus.COMPLETED);
            }
        }
    }
}
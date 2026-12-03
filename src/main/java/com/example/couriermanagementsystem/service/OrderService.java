package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.dto.request.CreateOrderRequest;
import com.example.couriermanagementsystem.dto.request.ParcelRequest;
import com.example.couriermanagementsystem.dto.response.OrderResponse;
import com.example.couriermanagementsystem.dto.response.OrderTrackingResponse;
import com.example.couriermanagementsystem.dto.response.ParcelTrackingResponse;
import com.example.couriermanagementsystem.entity.Location;
import com.example.couriermanagementsystem.entity.Order;
import com.example.couriermanagementsystem.entity.Parcel;
import com.example.couriermanagementsystem.entity.User;
import com.example.couriermanagementsystem.enums.OrderStatus;
import com.example.couriermanagementsystem.enums.ParcelStatus;
import com.example.couriermanagementsystem.repository.LocationRepository;
import com.example.couriermanagementsystem.repository.OrderRepository;
import com.example.couriermanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final LocationRepository locationRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        LocationRepository locationRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.locationRepository = locationRepository;
        this.userRepository = userRepository;
    }

    public OrderResponse createOrder(CreateOrderRequest request, String email) {

        User customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Location pickup = new Location();
        pickup.setAddress(request.getPickupAddress());
        pickup.setCity(request.getPickupCity());
        pickup.setPincode(request.getPickupPincode());


        Location drop = new Location();
        drop.setAddress(request.getDropAddress());
        drop.setCity(request.getDropCity());
        drop.setPincode(request.getDropPincode());

        locationRepository.save(pickup);
        locationRepository.save(drop);

        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(OrderStatus.CREATED);
        order.setPickupLocation(pickup);
        order.setDropLocation(drop);


        List<Parcel> parcelList = new ArrayList<>();

        for (ParcelRequest p : request.getParcels()) {
            Parcel parcel = new Parcel();
            parcel.setParcelName(p.getParcelName());
            parcel.setWeight(p.getWeight());
            parcel.setStatus(ParcelStatus.CREATED);
            parcel.setOrder(order);
            parcelList.add(parcel);
        }

        order.setParcels(parcelList);
        orderRepository.save(order);
        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                parcelList.size()
        );
    }

    public OrderTrackingResponse trackOrder(Long orderId, String email) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getCustomer().getEmail().equals(email)) {
            throw new RuntimeException("You are not allowed to view this order");
        }

        List<ParcelTrackingResponse> parcelResponses = order.getParcels()
                .stream()
                .map(p -> new ParcelTrackingResponse(
                        p.getParcelName(),
                        p.getWeight(),
                        p.getStatus().name()
                ))
                .toList();

        return new OrderTrackingResponse(
                order.getId(),
                order.getStatus().name(),

                order.getPickupLocation().getAddress(),
                order.getPickupLocation().getCity(),
                order.getPickupLocation().getPincode(),

                order.getDropLocation().getAddress(),
                order.getDropLocation().getCity(),
                order.getDropLocation().getPincode(),

                parcelResponses
        );
    }

}

package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.dto.request.CreateUserRequest;
import com.example.couriermanagementsystem.dto.response.UserResponse;
import com.example.couriermanagementsystem.entity.User;
import com.example.couriermanagementsystem.enums.UserRole;
import com.example.couriermanagementsystem.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository,
                        BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public void createUser(CreateUserRequest request) {

       if (userRepository.findByEmail(request.getEmail()).isPresent()) {
           throw new RuntimeException("Email already exists");
       }

        UserRole role;
        try {
            role = UserRole.valueOf(request.getRole().toUpperCase());
        } catch (Exception e) {
            throw new RuntimeException("Invalid role. Use MANAGER or AGENT");
        }

        if (role == UserRole.CUSTOMER) {
            throw new RuntimeException("Admin cannot create CUSTOMER");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);

        userRepository.save(user);
    }

    public List<UserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole().name()
                ))
                .toList();
    }
}

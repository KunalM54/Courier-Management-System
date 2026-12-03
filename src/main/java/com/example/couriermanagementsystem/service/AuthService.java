package com.example.couriermanagementsystem.service;

import com.example.couriermanagementsystem.config.JwtUtil;
import com.example.couriermanagementsystem.dto.request.LoginRequest;
import com.example.couriermanagementsystem.dto.request.RegisterRequest;
import com.example.couriermanagementsystem.dto.response.AuthResponse;
import com.example.couriermanagementsystem.entity.User;
import com.example.couriermanagementsystem.enums.UserRole;
import com.example.couriermanagementsystem.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }


    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(UserRole.CUSTOMER);
        userRepository.save(user);
        return "User registered successfully";
    }


    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));


        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // generate token
        String token = jwtUtil.generateToken(user);

        return new AuthResponse(token);
    }
}

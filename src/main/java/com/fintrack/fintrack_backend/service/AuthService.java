package com.fintrack.fintrack_backend.service;

import com.fintrack.fintrack_backend.dto.LoginRequest;
import com.fintrack.fintrack_backend.dto.RegisterRequest;
import com.fintrack.fintrack_backend.entity.User;
import com.fintrack.fintrack_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.fintrack.fintrack_backend.jwt.JwtUtil;
@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Autowired
    private JwtUtil jwtUtil;
    public String register(RegisterRequest request) {
        User existingUser = userRepository.findByEmail(
                request.getEmail());
        if (existingUser != null) {
            throw new RuntimeException(
                    "Email already exists");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));
        userRepository.save(user);

        return "User Registered Successfully";
    }

    public String login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail());
        if (user == null) {
            throw new RuntimeException("user not found");
        }
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return jwtUtil.generateToken(
                user.getEmail()
        );
    }

}

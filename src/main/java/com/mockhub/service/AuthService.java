package com.mockhub.service;

import com.mockhub.dto.AuthRequest;
import com.mockhub.dto.AuthResponse;
import com.mockhub.dto.SignupRequest;
import com.mockhub.entity.User;
import com.mockhub.repo.UserRepo;
import com.mockhub.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo repo;
    private final JwtService jwt;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthResponse signup(SignupRequest req) {
        if (repo.findByEmail(req.getEmail()).isPresent())
            throw new RuntimeException("User already exists");

        User user = repo.save(
                User.builder()
                        .name(req.getName())
                        .email(req.getEmail())
                        .password(encoder.encode(req.getPassword()))
                        .googleUser(false)
                        .build()
        );

        return new AuthResponse(jwt.generateToken(user.getEmail()), user.getName(), user.getEmail());
    }

    public AuthResponse login(AuthRequest req) {
        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.getPassword(), user.getPassword()))
            throw new RuntimeException("Invalid password");

        return new AuthResponse(jwt.generateToken(user.getEmail()), user.getName(), user.getEmail());
    }
}

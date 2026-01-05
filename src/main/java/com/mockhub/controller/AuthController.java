package com.mockhub.controller;

import com.mockhub.dto.AuthRequest;
import com.mockhub.dto.AuthResponse;
import com.mockhub.dto.SignupRequest;
import com.mockhub.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    private final AuthService service;

    @PostMapping("/signup")
    public AuthResponse signup(@RequestBody SignupRequest req) {
        return service.signup(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        return service.login(req);
    }
}

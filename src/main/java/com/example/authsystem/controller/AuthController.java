package com.example.authsystem.controller;

import com.example.authsystem.dto.ApiMessageResponse;
import com.example.authsystem.dto.AuthRequest;
import com.example.authsystem.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiMessageResponse> register(@Valid @RequestBody AuthRequest authRequest) {
        authService.register(authRequest.getEmail(), authRequest.getPassword());
        return ResponseEntity.ok(new ApiMessageResponse("User registered successfully."));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiMessageResponse> login(@Valid @RequestBody AuthRequest authRequest) {
        authService.login(authRequest.getEmail(), authRequest.getPassword());
        return ResponseEntity.ok(new ApiMessageResponse("Login successful"));
    }
}
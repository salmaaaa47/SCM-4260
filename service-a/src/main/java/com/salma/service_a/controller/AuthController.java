package com.salma.service_a.controller;

import com.salma.service_a.security.JwtService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @GetMapping("/auth/token")
    public String generateToken(
            @RequestParam String username,
            @RequestParam(defaultValue = "USER") String role) {

        return jwtService.generateToken(username, role);
    }
}
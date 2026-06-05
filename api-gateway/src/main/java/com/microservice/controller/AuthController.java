package com.microservice.controller;

import com.microservice.configuration.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/auth/login")
    public String login(@RequestParam String username) {
        return jwtUtil.generateToken(username);
    }
}

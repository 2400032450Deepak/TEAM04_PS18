package com.klef.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.auth.dto.*;
import com.klef.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController
{
    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request)
    {
        return service.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request)
    {
        return service.login(request);
    }
}
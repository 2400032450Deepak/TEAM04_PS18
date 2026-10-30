package com.klef.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.user.dto.AuthResponse;
import com.klef.user.dto.LoginRequest;
import com.klef.user.dto.RegisterRequest;
import com.klef.user.service.AuthService;

@RestController
@RequestMapping("/user")
public class UserController
{
    @Autowired
    private AuthService authService;


    // =========================================================
    // TEST
    // =========================================================

    @GetMapping("/test")
    public String test()
    {
        return "User Service is running";
    }


    // =========================================================
    // REGISTER
    // =========================================================

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request)
    {
        return authService.register(request);
    }


    // =========================================================
    // LOGIN
    // =========================================================

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request)
    {
        return authService.login(request);
    }
}

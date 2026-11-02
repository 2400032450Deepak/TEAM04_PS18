package com.klef.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.klef.user.dto.AuthResponse;
import com.klef.user.dto.LoginRequest;
import com.klef.user.dto.RegisterRequest;
import com.klef.user.dto.UserProfileResponse;
import com.klef.user.dto.ValidateResponse;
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

    // =========================================================
    // VALIDATE TOKEN  (public — used by API Gateway / other services)
    // GET /user/validate?token=<jwt>
    // =========================================================
    @GetMapping("/validate")
    public ValidateResponse validate(@RequestParam String token)
    {
        return authService.validate(token);
    }

    // =========================================================
    // GET CURRENT USER PROFILE  (protected)
    // =========================================================
    @GetMapping("/profile")
    public UserProfileResponse profile()
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return authService.getProfile(email);
    }
}

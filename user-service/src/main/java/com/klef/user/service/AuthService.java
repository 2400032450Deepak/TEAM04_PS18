package com.klef.user.service;

import com.klef.user.dto.AuthResponse;
import com.klef.user.dto.LoginRequest;
import com.klef.user.dto.RegisterRequest;
import com.klef.user.dto.UserProfileResponse;
import com.klef.user.dto.ValidateResponse;

public interface AuthService
{
    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    // Validate a JWT token and return its claims
    ValidateResponse validate(String token);

    // Return full profile of the currently authenticated user
    UserProfileResponse getProfile(String email);
}

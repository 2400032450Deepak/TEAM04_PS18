package com.klef.user.service;

import com.klef.user.dto.AuthResponse;
import com.klef.user.dto.LoginRequest;
import com.klef.user.dto.RegisterRequest;

public interface AuthService
{
    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}

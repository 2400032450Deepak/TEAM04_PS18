package com.klef.auth.service;

import com.klef.auth.dto.LoginRequest;
import com.klef.auth.dto.RegisterRequest;

public interface AuthService
{
    String register(RegisterRequest request);
    String login(LoginRequest request);
}
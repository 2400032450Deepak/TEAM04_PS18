package com.klef.auth.service;

import com.klef.auth.dto.AuthResponse;
import com.klef.auth.dto.LoginRequest;
import com.klef.auth.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
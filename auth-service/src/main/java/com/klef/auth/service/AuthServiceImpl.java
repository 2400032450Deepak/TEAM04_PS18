package com.klef.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.auth.dto.*;
import com.klef.auth.entity.User;
import com.klef.auth.repository.UserRepository;

@Service
public class AuthServiceImpl implements AuthService
{
    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public String register(RegisterRequest request)
    {
        User user = new User();
        user.setFullname(request.getFullname());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        repo.save(user);
        return "User Registered Successfully";
    }

    @Override
    public String login(LoginRequest request)
    {
        User user = repo.findByEmail(request.getEmail()).orElse(null);

        if(user == null)
            return "Invalid Email";

        if(!encoder.matches(request.getPassword(), user.getPassword()))
            return "Invalid Password";

        return "JWT_TOKEN_GENERATED";
    }
}
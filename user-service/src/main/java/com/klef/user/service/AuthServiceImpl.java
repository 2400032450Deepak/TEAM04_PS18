package com.klef.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.klef.user.dto.AuthResponse;
import com.klef.user.dto.LoginRequest;
import com.klef.user.dto.RegisterRequest;
import com.klef.user.dto.UserProfileResponse;
import com.klef.user.dto.ValidateResponse;
import com.klef.user.entity.User;
import com.klef.user.repository.UserRepository;
import com.klef.user.security.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService
{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // =========================================================
    // REGISTER
    // =========================================================
    @Override
    public String register(RegisterRequest request)
    {
        if (userRepository.findByEmail(request.getEmail()).isPresent())
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email already registered"
            );
        }

        User user = new User();
        user.setFullname(request.getFullname());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        userRepository.save(user);

        return "Registration successful";
    }

    // =========================================================
    // LOGIN
    // =========================================================
    @Override
    public AuthResponse login(LoginRequest request)
    {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid email or password"
                ));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword()))
        {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password"
            );
        }

        // Load UserDetails so JwtUtil can read authorities
        org.springframework.security.core.userdetails.UserDetails userDetails =
                userService.loadUserByUsername(user.getEmail());

        String token = jwtUtil.generateToken(userDetails);
        return new AuthResponse(token, user.getEmail(), user.getRole());
    }

    // =========================================================
    // VALIDATE TOKEN
    // =========================================================
    @Override
    public ValidateResponse validate(String token)
    {
        try
        {
            String email = jwtUtil.extractUsername(token);
            org.springframework.security.core.userdetails.UserDetails userDetails =
                    userService.loadUserByUsername(email);

            boolean isValid = jwtUtil.validateToken(token, userDetails);
            if (isValid)
            {
                String role = userDetails.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority();
                return new ValidateResponse(true, email, role);
            }
            return new ValidateResponse(false, null, null);
        }
        catch (Exception e)
        {
            return new ValidateResponse(false, null, null);
        }
    }

    // =========================================================
    // GET PROFILE
    // =========================================================
    @Override
    public UserProfileResponse getProfile(String email)
    {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
        return new UserProfileResponse(
                user.getId(),
                user.getFullname(),
                user.getEmail(),
                user.getRole()
        );
    }
}

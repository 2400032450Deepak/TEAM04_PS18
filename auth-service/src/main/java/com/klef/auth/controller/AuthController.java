package com.klef.auth.controller;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.*;

import com.klef.auth.dto.*;
import com.klef.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @Autowired
    private JwtEncoder jwtEncoder;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        String result = service.login(request);

        if ("JWT_TOKEN_GENERATED".equals(result)) {

            Instant now = Instant.now();

            // Tell the encoder explicitly to use HS256 for a symmetric key
            JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();

            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .subject(request.getEmail())
                    .claim("role", "USER")
                    .issuedAt(now)
                    .expiresAt(now.plusSeconds(3600))
                    .build();

            return jwtEncoder
                    .encode(JwtEncoderParameters.from(jwsHeader, claims)) // <-- pass jwsHeader now
                    .getTokenValue();
        }

        return result; 
    }
}
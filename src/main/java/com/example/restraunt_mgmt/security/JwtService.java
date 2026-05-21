package com.example.restraunt_mgmt.security;


import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.access-token-expiry-ms}")
    private Long accessTokenExpiry;

    @Value("${app.jwt.refresh-token-expiry-ms}")
    private Long refreshTokenExpiry;


    private SecretKey getSigningKey() {

        byte[] keyBytes = secret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }

}

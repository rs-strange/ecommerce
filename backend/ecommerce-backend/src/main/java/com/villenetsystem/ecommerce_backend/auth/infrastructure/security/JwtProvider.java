package com.villenetsystem.ecommerce_backend.auth.infrastructure.security;


import com.villenetsystem.ecommerce_backend.auth.application.TokenService;
import com.villenetsystem.ecommerce_backend.auth.domain.model.AuthToken;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtProvider implements TokenService {

    Logger logger = LoggerFactory.getLogger(JwtProvider.class);

    private final SecretKey secretKey;

    private final Long expirationMillis;

    public JwtProvider(SecretKey secretKey, Long expirationMillis) {
        this.secretKey = secretKey;
        this.expirationMillis = expirationMillis;
    }

    @Override
    public AuthToken generateToken(String userId, String email) {
        logger.info("Generating token for user {} with email {} ...", userId, email);
        String token = Jwts.builder()
                .setSubject(userId)
                .claim("email", email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMillis))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();

        return new AuthToken(token);
    }
}

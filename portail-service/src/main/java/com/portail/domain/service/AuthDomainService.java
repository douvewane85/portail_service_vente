package com.portail.domain.service;

import com.portail.domain.model.User;
import com.portail.domain.service.port.PasswordEncoderPort;
import com.portail.domain.service.port.TokenProviderPort;
import io.jsonwebtoken.Claims;

public class AuthDomainService {

    private final PasswordEncoderPort passwordEncoder;
    private final TokenProviderPort tokenProvider;

    public AuthDomainService(PasswordEncoderPort passwordEncoder, TokenProviderPort tokenProvider) {
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    public boolean verifyPassword(String raw, User user) {
        return passwordEncoder.matches(raw, user.getPassword().hashedValue());
    }

    public String generateAccessToken(User user) {
        return tokenProvider.generateAccessToken(user);
    }

    public String generateRefreshToken(User user) {
        return tokenProvider.generateRefreshToken(user);
    }

    public Claims validateToken(String token) {
        return tokenProvider.validateToken(token);
    }
}

package com.portail.domain.service.port;

import com.portail.domain.model.User;
import io.jsonwebtoken.Claims;

public interface TokenProviderPort {
    String generateAccessToken(User user);
    String generateRefreshToken(User user);
    Claims validateToken(String token);
}

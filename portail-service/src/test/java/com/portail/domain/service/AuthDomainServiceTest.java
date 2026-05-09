package com.portail.domain.service;

import com.portail.domain.model.Email;
import com.portail.domain.model.Password;
import com.portail.domain.model.User;
import com.portail.domain.model.UserId;
import com.portail.domain.model.Username;
import com.portail.domain.service.port.PasswordEncoderPort;
import com.portail.domain.service.port.TokenProviderPort;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class AuthDomainServiceTest {

    private PasswordEncoderPort passwordEncoder;
    private TokenProviderPort tokenProvider;
    private AuthDomainService authDomainService;

    @BeforeEach
    void setUp() {
        passwordEncoder = Mockito.mock(PasswordEncoderPort.class);
        tokenProvider = Mockito.mock(TokenProviderPort.class);
        authDomainService = new AuthDomainService(passwordEncoder, tokenProvider);
    }

    @Test
    void testVerifyPassword_success() {
        User user = new User(new UserId(1L), new Username("test"), new Email("test@test.com"), new Password("hashed"), List.of(), List.of());
        when(passwordEncoder.matches("rawPassword", "hashed")).thenReturn(true);

        boolean result = authDomainService.verifyPassword("rawPassword", user);

        assertTrue(result);
    }

    @Test
    void testGenerateAccessToken() {
        User user = new User(new UserId(1L), new Username("test"), new Email("test@test.com"), new Password("hashed"), List.of(), List.of());
        when(tokenProvider.generateAccessToken(user)).thenReturn("access-token");

        String token = authDomainService.generateAccessToken(user);

        assertEquals("access-token", token);
    }

    @Test
    void testGenerateRefreshToken() {
         User user = new User(new UserId(1L), new Username("test"), new Email("test@test.com"), new Password("hashed"), List.of(), List.of());
        when(tokenProvider.generateRefreshToken(user)).thenReturn("refresh-token");

        String token = authDomainService.generateRefreshToken(user);

        assertEquals("refresh-token", token);
    }

    @Test
    void testValidateToken() {
        Claims mockClaims = Mockito.mock(Claims.class);
        when(tokenProvider.validateToken("valid-token")).thenReturn(mockClaims);

        Claims result = authDomainService.validateToken("valid-token");

        assertEquals(mockClaims, result);
    }
}

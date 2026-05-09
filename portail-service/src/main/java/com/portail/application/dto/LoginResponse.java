package com.portail.application.dto;

public record LoginResponse(
        String accessToken,
        String refreshToken
) {}

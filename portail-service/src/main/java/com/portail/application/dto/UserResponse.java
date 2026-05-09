package com.portail.application.dto;

public record UserResponse(
        Long id,
        String username,
        String email
) {}

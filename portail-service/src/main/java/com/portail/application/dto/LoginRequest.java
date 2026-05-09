package com.portail.application.dto;

public record LoginRequest(
        String username,
        String password
) {}

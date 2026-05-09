package com.portail.application.dto;

import java.util.List;

public record RegisterRequest(
        String username,
        String email,
        String password,
        List<String> roles
) {}

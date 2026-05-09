package com.produit.application.dto;

import java.util.List;

public record TokenValidationResponse(
        boolean valid,
        String username,
        Long userId,
        List<String> roles,
        List<String> permissions
) {}

package com.portail.application.dto;

import java.util.List;

public record AppWithPermissionsResponse(
        Long applicationId,
        String appName,
        String baseUrl,
        String description,
        List<String> permissions
) {}

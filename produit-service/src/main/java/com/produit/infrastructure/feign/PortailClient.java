package com.produit.infrastructure.feign;

import com.produit.application.dto.TokenValidationResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "portail-service",
        url = "${portail.base-url}",
        configuration = FeignSecurityConfig.class
)
public interface PortailClient {

    @GetMapping("/api/auth/validate")
    TokenValidationResponse validateToken(
            @RequestHeader("Authorization") String bearerToken
    );
}

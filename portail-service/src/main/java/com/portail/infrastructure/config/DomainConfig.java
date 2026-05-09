package com.portail.infrastructure.config;

import com.portail.domain.repository.ApplicationRepository;
import com.portail.domain.service.AuthDomainService;
import com.portail.domain.service.PermissionDomainService;
import com.portail.domain.service.port.PasswordEncoderPort;
import com.portail.domain.service.port.TokenProviderPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public AuthDomainService authDomainService(PasswordEncoderPort passwordEncoder, TokenProviderPort tokenProvider) {
        return new AuthDomainService(passwordEncoder, tokenProvider);
    }

    @Bean
    public PermissionDomainService permissionDomainService(ApplicationRepository applicationRepository) {
        return new PermissionDomainService(applicationRepository);
    }
}

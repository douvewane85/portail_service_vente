package com.vente.infrastructure.config;

import com.vente.domain.service.VenteDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public VenteDomainService venteDomainService() {
        return new VenteDomainService();
    }
}

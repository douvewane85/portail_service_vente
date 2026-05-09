package com.produit.infrastructure.config;

import com.produit.domain.service.StockDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public StockDomainService stockDomainService() {
        return new StockDomainService();
    }
}

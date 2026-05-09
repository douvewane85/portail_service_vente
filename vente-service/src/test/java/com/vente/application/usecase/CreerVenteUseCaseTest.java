package com.vente.application.usecase;

import com.vente.application.dto.LigneVenteDto;
import com.vente.application.dto.VenteRequest;
import com.vente.application.dto.VenteResponse;
import com.vente.application.mapper.VenteDtoMapper;
import com.vente.domain.model.ClientNom;
import com.vente.domain.model.LigneVente;
import com.vente.domain.model.Money;
import com.vente.domain.model.Vente;
import com.vente.domain.model.VenteId;
import com.vente.domain.repository.VenteRepository;
import com.vente.domain.service.VenteDomainService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CreerVenteUseCaseTest {

    private VenteRepository venteRepository;
    private VenteDomainService venteDomainService;
    private VenteDtoMapper mapper;
    private CreerVenteUseCase creerVenteUseCase;

    @BeforeEach
    void setUp() {
        venteRepository = Mockito.mock(VenteRepository.class);
        venteDomainService = Mockito.mock(VenteDomainService.class);
        mapper = Mockito.mock(VenteDtoMapper.class);
        creerVenteUseCase = new CreerVenteUseCase(venteRepository, venteDomainService, mapper);
    }

    @Test
    void execute_success() {
        LigneVenteDto ligneDto = new LigneVenteDto(1L, 2, new BigDecimal("10.0"), "EUR");
        VenteRequest request = new VenteRequest("Client A", List.of(ligneDto));
        
        LigneVente ligneMock = Mockito.mock(LigneVente.class);
        when(mapper.toLigneVenteDomain(ligneDto)).thenReturn(ligneMock);

        Vente savedVente = Mockito.mock(Vente.class);
        when(venteRepository.save(any(Vente.class))).thenReturn(savedVente);
        
        VenteResponse expectedResponse = new VenteResponse(1L, "Client A", LocalDate.now(), new BigDecimal("20.0"), "EUR", "BROUILLON", List.of(ligneDto));
        when(mapper.toResponse(savedVente)).thenReturn(expectedResponse);

        VenteResponse response = creerVenteUseCase.execute(request);

        assertNotNull(response);
        assertEquals("Client A", response.clientNom());
        verify(venteDomainService).validerLignes(any(Vente.class));
        verify(venteDomainService).calculerMontant(any(Vente.class));
        verify(venteRepository).save(any(Vente.class));
    }
}

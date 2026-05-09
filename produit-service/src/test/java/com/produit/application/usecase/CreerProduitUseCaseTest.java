package com.produit.application.usecase;

import com.produit.application.dto.ProduitRequest;
import com.produit.application.dto.ProduitResponse;
import com.produit.application.mapper.ProduitDtoMapper;
import com.produit.domain.model.Produit;
import com.produit.domain.repository.ProduitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class CreerProduitUseCaseTest {

    private ProduitRepository produitRepository;
    private ProduitDtoMapper mapper;
    private CreerProduitUseCase useCase;

    @BeforeEach
    void setUp() {
        produitRepository = Mockito.mock(ProduitRepository.class);
        mapper = Mockito.mock(ProduitDtoMapper.class);
        useCase = new CreerProduitUseCase(produitRepository, mapper);
    }

    @Test
    void execute_success() {
        ProduitRequest request = new ProduitRequest("Prod", "Desc", BigDecimal.TEN, "EUR", 100, 1L);
        Produit savedProduit = Mockito.mock(Produit.class);
        when(produitRepository.save(any(Produit.class))).thenReturn(savedProduit);
        
        ProduitResponse response = new ProduitResponse(1L, "Prod", "Desc", BigDecimal.TEN, "EUR", 100, 1L);
        when(mapper.toResponse(savedProduit)).thenReturn(response);

        ProduitResponse result = useCase.execute(request);

        assertEquals("Prod", result.nom());
        assertEquals(100, result.stock());
    }
}

package com.produit.domain.service;

import com.produit.domain.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class StockDomainServiceTest {

    private StockDomainService stockDomainService;

    @BeforeEach
    void setUp() {
        stockDomainService = new StockDomainService();
    }

    @Test
    void verifierDisponibilite_success() {
        Produit produit = new Produit(new ProduitId(1L), new NomProduit("P1"), "D", new Money(BigDecimal.TEN, "EUR"), new Stock(10), new CategorieId(1L));
        assertTrue(stockDomainService.verifierDisponibilite(produit, 5));
    }

    @Test
    void verifierDisponibilite_fail() {
        Produit produit = new Produit(new ProduitId(1L), new NomProduit("P1"), "D", new Money(BigDecimal.TEN, "EUR"), new Stock(2), new CategorieId(1L));
        assertFalse(stockDomainService.verifierDisponibilite(produit, 5));
    }

    @Test
    void decrementerStock_success() {
        Produit produit = new Produit(new ProduitId(1L), new NomProduit("P1"), "D", new Money(BigDecimal.TEN, "EUR"), new Stock(10), new CategorieId(1L));
        Stock newStock = stockDomainService.decrementerStock(produit, 3);
        assertEquals(7, newStock.value());
        assertEquals(7, produit.getStock().value());
    }
}

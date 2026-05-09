package com.vente.domain.service;

import com.vente.domain.exception.DomainException;
import com.vente.domain.model.ClientNom;
import com.vente.domain.model.LigneVente;
import com.vente.domain.model.LigneVenteId;
import com.vente.domain.model.Money;
import com.vente.domain.model.ProduitId;
import com.vente.domain.model.Quantite;
import com.vente.domain.model.Vente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VenteDomainServiceTest {

    private VenteDomainService venteDomainService;

    @BeforeEach
    void setUp() {
        venteDomainService = new VenteDomainService();
    }

    @Test
    void validerLignes_throwsException_whenLignesEmpty() {
        Vente vente = Vente.create(new ClientNom("Test Client"));
        
        assertThrows(DomainException.class, () -> venteDomainService.validerLignes(vente));
    }

    @Test
    void validerLignes_success_whenLignesNotEmpty() {
        Vente vente = Vente.create(new ClientNom("Test Client"));
        LigneVente ligne = new LigneVente(new LigneVenteId(1L), new ProduitId(1L), new Quantite(2), new Money(new BigDecimal("10.0"), "EUR"));
        vente.addLigne(ligne);

        // Should not throw exception
        venteDomainService.validerLignes(vente);
    }

    @Test
    void calculerMontant_success() {
        Vente vente = Vente.create(new ClientNom("Test Client"));
        LigneVente ligne1 = new LigneVente(new LigneVenteId(1L), new ProduitId(1L), new Quantite(2), new Money(new BigDecimal("10.0"), "EUR"));
        LigneVente ligne2 = new LigneVente(new LigneVenteId(2L), new ProduitId(2L), new Quantite(1), new Money(new BigDecimal("15.0"), "EUR"));
        vente.addLigne(ligne1); // 20.0 EUR
        vente.addLigne(ligne2); // 15.0 EUR

        Money total = venteDomainService.calculerMontant(vente);

        assertEquals(new BigDecimal("35.0"), total.montant());
        assertEquals("EUR", total.devise());
        assertEquals(new BigDecimal("35.0"), vente.getMontantTotal().montant());
    }
}

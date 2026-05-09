package com.vente.application.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record VenteResponse(
        Long venteId,
        String clientNom,
        LocalDate dateVente,
        BigDecimal montantTotal,
        String devise,
        String statut,
        List<LigneVenteDto> lignes
) {}

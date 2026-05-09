package com.vente.application.dto;

import java.util.List;

public record VenteRequest(
        String clientNom,
        List<LigneVenteDto> lignes
) {}

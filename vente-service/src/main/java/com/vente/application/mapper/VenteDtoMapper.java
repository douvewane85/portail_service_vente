package com.vente.application.mapper;

import com.vente.application.dto.LigneVenteDto;
import com.vente.application.dto.VenteResponse;
import com.vente.domain.model.LigneVente;
import com.vente.domain.model.LigneVenteId;
import com.vente.domain.model.Money;
import com.vente.domain.model.ProduitId;
import com.vente.domain.model.Quantite;
import com.vente.domain.model.Vente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface VenteDtoMapper {

    default VenteResponse toResponse(Vente vente) {
        if (vente == null) {
            return null;
        }

        List<LigneVenteDto> lignesDto = vente.getLignes().stream()
                .map(this::toLigneVenteDto)
                .collect(Collectors.toList());

        return new VenteResponse(
                vente.getVenteId() != null ? vente.getVenteId().value() : null,
                vente.getClientNom().value(),
                vente.getDateVente(),
                vente.getMontantTotal() != null ? vente.getMontantTotal().montant() : null,
                vente.getMontantTotal() != null ? vente.getMontantTotal().devise() : null,
                vente.getStatut().name(),
                lignesDto
        );
    }

    default LigneVenteDto toLigneVenteDto(LigneVente ligneVente) {
        if (ligneVente == null) {
            return null;
        }
        return new LigneVenteDto(
                ligneVente.getProduitId().value(),
                ligneVente.getQuantite().value(),
                ligneVente.getPrixUnitaire().montant(),
                ligneVente.getPrixUnitaire().devise()
        );
    }

    default LigneVente toLigneVenteDomain(LigneVenteDto dto) {
        if (dto == null) {
            return null;
        }
        return new LigneVente(
                new LigneVenteId(-1L), // Typically generated later
                new ProduitId(dto.produitId()),
                new Quantite(dto.quantite()),
                new Money(dto.prixUnitaire(), dto.devise())
        );
    }
}

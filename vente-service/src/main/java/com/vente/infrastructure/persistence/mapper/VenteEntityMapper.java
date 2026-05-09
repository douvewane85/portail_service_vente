package com.vente.infrastructure.persistence.mapper;

import com.vente.domain.model.ClientNom;
import com.vente.domain.model.LigneVente;
import com.vente.domain.model.LigneVenteId;
import com.vente.domain.model.Money;
import com.vente.domain.model.ProduitId;
import com.vente.domain.model.Quantite;
import com.vente.domain.model.StatutVente;
import com.vente.domain.model.Vente;
import com.vente.domain.model.VenteId;
import com.vente.infrastructure.persistence.entity.LigneVenteEntity;
import com.vente.infrastructure.persistence.entity.VenteEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface VenteEntityMapper {

    default Vente toDomain(VenteEntity entity) {
        if (entity == null) {
            return null;
        }

        List<LigneVente> lignes = entity.getLignes().stream()
                .map(this::toLigneVenteDomain)
                .collect(Collectors.toList());

        Money montantTotal = null;
        if (entity.getMontantTotalMontant() != null && entity.getMontantTotalDevise() != null) {
            montantTotal = new Money(entity.getMontantTotalMontant(), entity.getMontantTotalDevise());
        }

        return new Vente(
                new VenteId(entity.getId()),
                new ClientNom(entity.getClientNom()),
                entity.getDateVente(),
                montantTotal,
                entity.getStatut() != null ? StatutVente.valueOf(entity.getStatut()) : null,
                lignes
        );
    }

    default VenteEntity toEntity(Vente domain) {
        if (domain == null) {
            return null;
        }

        VenteEntity entity = new VenteEntity();
        if (domain.getVenteId() != null && domain.getVenteId().value() != null) {
             entity.setId(domain.getVenteId().value());
        }
        
        if (domain.getClientNom() != null) {
            entity.setClientNom(domain.getClientNom().value());
        }
        
        entity.setDateVente(domain.getDateVente());
        
        if (domain.getMontantTotal() != null) {
            entity.setMontantTotalMontant(domain.getMontantTotal().montant());
            entity.setMontantTotalDevise(domain.getMontantTotal().devise());
        }

        if (domain.getStatut() != null) {
            entity.setStatut(domain.getStatut().name());
        }

        List<LigneVenteEntity> ligneEntities = domain.getLignes().stream()
                .map(this::toLigneVenteEntity)
                .collect(Collectors.toList());
        entity.setLignes(new ArrayList<>(ligneEntities));

        return entity;
    }

    default LigneVente toLigneVenteDomain(LigneVenteEntity entity) {
        if (entity == null) {
            return null;
        }
        return new LigneVente(
                new LigneVenteId(entity.getId()),
                new ProduitId(entity.getProduitId()),
                new Quantite(entity.getQuantite()),
                new Money(entity.getPrixUnitaireMontant(), entity.getPrixUnitaireDevise())
        );
    }

    default LigneVenteEntity toLigneVenteEntity(LigneVente domain) {
        if (domain == null) {
            return null;
        }
        LigneVenteEntity entity = new LigneVenteEntity();
        if (domain.getLigneVenteId() != null && domain.getLigneVenteId().value() != -1L) {
            entity.setId(domain.getLigneVenteId().value());
        }
        if (domain.getProduitId() != null) {
            entity.setProduitId(domain.getProduitId().value());
        }
        if (domain.getQuantite() != null) {
            entity.setQuantite(domain.getQuantite().value());
        }
        if (domain.getPrixUnitaire() != null) {
            entity.setPrixUnitaireMontant(domain.getPrixUnitaire().montant());
            entity.setPrixUnitaireDevise(domain.getPrixUnitaire().devise());
        }
        return entity;
    }
}

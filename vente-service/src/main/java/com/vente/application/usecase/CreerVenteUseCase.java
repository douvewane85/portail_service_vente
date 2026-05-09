package com.vente.application.usecase;

import com.vente.application.dto.VenteRequest;
import com.vente.application.dto.VenteResponse;
import com.vente.application.mapper.VenteDtoMapper;
import com.vente.domain.model.ClientNom;
import com.vente.domain.model.LigneVente;
import com.vente.domain.model.Vente;
import com.vente.domain.repository.VenteRepository;
import com.vente.domain.service.VenteDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreerVenteUseCase {

    private final VenteRepository venteRepository;
    private final VenteDomainService venteDomainService;
    private final VenteDtoMapper mapper;

    public CreerVenteUseCase(VenteRepository venteRepository, VenteDomainService venteDomainService, VenteDtoMapper mapper) {
        this.venteRepository = venteRepository;
        this.venteDomainService = venteDomainService;
        this.mapper = mapper;
    }

    @Transactional
    public VenteResponse execute(VenteRequest request) {
        ClientNom clientNom = new ClientNom(request.clientNom());
        Vente vente = Vente.create(clientNom);

        if (request.lignes() != null) {
            for (var ligneDto : request.lignes()) {
                LigneVente ligne = mapper.toLigneVenteDomain(ligneDto);
                vente.addLigne(ligne);
            }
        }

        venteDomainService.validerLignes(vente);
        venteDomainService.calculerMontant(vente);

        Vente savedVente = venteRepository.save(vente);
        
        // Un événement VenteCreeeEvent pourrait être publié ici via un DomainEventPublisher

        return mapper.toResponse(savedVente);
    }
}

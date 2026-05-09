package com.vente.application.usecase;

import com.vente.application.dto.VenteResponse;
import com.vente.application.mapper.VenteDtoMapper;
import com.vente.domain.exception.ResourceNotFoundException;
import com.vente.domain.model.Vente;
import com.vente.domain.model.VenteId;
import com.vente.domain.repository.VenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AnnulerVenteUseCase {

    private final VenteRepository venteRepository;
    private final VenteDtoMapper mapper;

    public AnnulerVenteUseCase(VenteRepository venteRepository, VenteDtoMapper mapper) {
        this.venteRepository = venteRepository;
        this.mapper = mapper;
    }

    @Transactional
    public VenteResponse execute(Long venteIdValue) {
        VenteId id = new VenteId(venteIdValue);
        Vente vente = venteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vente", "id", venteIdValue));

        vente.annuler();
        Vente savedVente = venteRepository.save(vente);

        // VenteAnnuleeEvent could be published here

        return mapper.toResponse(savedVente);
    }
}

package com.vente.application.usecase;

import com.vente.application.dto.VenteResponse;
import com.vente.application.mapper.VenteDtoMapper;
import com.vente.domain.exception.ResourceNotFoundException;
import com.vente.domain.model.Vente;
import com.vente.domain.model.VenteId;
import com.vente.domain.repository.VenteRepository;
import org.springframework.stereotype.Service;

@Service
public class GetVenteUseCase {

    private final VenteRepository venteRepository;
    private final VenteDtoMapper mapper;

    public GetVenteUseCase(VenteRepository venteRepository, VenteDtoMapper mapper) {
        this.venteRepository = venteRepository;
        this.mapper = mapper;
    }

    public VenteResponse execute(Long venteIdValue) {
        VenteId id = new VenteId(venteIdValue);
        Vente vente = venteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vente", "id", venteIdValue));

        return mapper.toResponse(vente);
    }
}

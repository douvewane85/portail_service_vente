package com.vente.application.usecase;

import com.vente.application.dto.VenteResponse;
import com.vente.application.mapper.VenteDtoMapper;
import com.vente.domain.repository.VenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListVentesUseCase {

    private final VenteRepository venteRepository;
    private final VenteDtoMapper mapper;

    public ListVentesUseCase(VenteRepository venteRepository, VenteDtoMapper mapper) {
        this.venteRepository = venteRepository;
        this.mapper = mapper;
    }

    public List<VenteResponse> execute() {
        return venteRepository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}

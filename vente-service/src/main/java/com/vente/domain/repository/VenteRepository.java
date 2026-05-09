package com.vente.domain.repository;

import com.vente.domain.model.ClientNom;
import com.vente.domain.model.Vente;
import com.vente.domain.model.VenteId;

import java.util.List;
import java.util.Optional;

public interface VenteRepository {
    Optional<Vente> findById(VenteId id);
    List<Vente> findAll();
    List<Vente> findByClientNom(ClientNom clientNom);
    Vente save(Vente vente);
    void delete(VenteId id);
}

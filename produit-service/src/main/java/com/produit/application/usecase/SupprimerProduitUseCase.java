package com.produit.application.usecase;

import com.produit.domain.model.ProduitId;
import com.produit.domain.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SupprimerProduitUseCase {

    private final ProduitRepository produitRepository;

    public SupprimerProduitUseCase(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Transactional
    public void execute(Long id) {
        produitRepository.delete(new ProduitId(id));
    }
}

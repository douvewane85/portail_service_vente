package com.vente.domain.service;

import com.vente.domain.model.Money;
import com.vente.domain.model.Vente;

public class VenteDomainService {

    public void validerLignes(Vente vente) {
        vente.validerLignes();
    }

    public Money calculerMontant(Vente vente) {
        vente.calculerMontant();
        return vente.getMontantTotal();
    }
}

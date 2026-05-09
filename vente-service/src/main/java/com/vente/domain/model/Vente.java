package com.vente.domain.model;

import com.vente.domain.exception.DomainException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Vente {
    private final VenteId venteId;
    private final ClientNom clientNom;
    private final LocalDate dateVente;
    private Money montantTotal;
    private StatutVente statut;
    private final List<LigneVente> lignes;

    public Vente(VenteId venteId, ClientNom clientNom, LocalDate dateVente, Money montantTotal, StatutVente statut, List<LigneVente> lignes) {
        if (clientNom == null) {
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        }
        this.venteId = venteId;
        this.clientNom = clientNom;
        this.dateVente = dateVente != null ? dateVente : LocalDate.now();
        this.montantTotal = montantTotal; // Could be null initially, calculated later
        this.statut = statut != null ? statut : StatutVente.BROUILLON;
        this.lignes = lignes != null ? new ArrayList<>(lignes) : new ArrayList<>();
    }

    public static Vente create(ClientNom clientNom) {
        return new Vente(null, clientNom, LocalDate.now(), null, StatutVente.BROUILLON, new ArrayList<>());
    }

    public void validerLignes() {
        if (this.lignes.isEmpty()) {
            throw new DomainException("Une vente doit contenir au moins une ligne");
        }
    }

    public void calculerMontant() {
        if (this.lignes.isEmpty()) {
            return;
        }
        Money total = this.lignes.get(0).sousTotal();
        for (int i = 1; i < this.lignes.size(); i++) {
            total = total.add(this.lignes.get(i).sousTotal());
        }
        this.montantTotal = total;
    }

    public void confirmer() {
        if (this.statut != StatutVente.BROUILLON) {
            throw new DomainException("Seule une vente en brouillon peut être confirmée");
        }
        this.validerLignes();
        this.calculerMontant();
        this.statut = StatutVente.CONFIRMEE;
    }

    public void annuler() {
        if (this.statut == StatutVente.ANNULEE) {
            throw new DomainException("La vente est déjà annulée");
        }
        this.statut = StatutVente.ANNULEE;
    }

    public void addLigne(LigneVente ligne) {
        if (this.statut != StatutVente.BROUILLON) {
            throw new DomainException("Impossible de modifier une vente qui n'est pas en brouillon");
        }
        this.lignes.add(ligne);
    }

    public VenteId getVenteId() {
        return venteId;
    }

    public ClientNom getClientNom() {
        return clientNom;
    }

    public LocalDate getDateVente() {
        return dateVente;
    }

    public Money getMontantTotal() {
        return montantTotal;
    }

    public StatutVente getStatut() {
        return statut;
    }

    public List<LigneVente> getLignes() {
        return Collections.unmodifiableList(lignes);
    }
}

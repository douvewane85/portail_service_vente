package com.produit.domain.service;

import com.produit.domain.model.Produit;
import com.produit.domain.model.Stock;

public class StockDomainService {

    public boolean verifierDisponibilite(Produit produit, int qteRequested) {
        return produit.getStock().value() >= qteRequested;
    }

    public Stock decrementerStock(Produit produit, int qte) {
        Stock currentStock = produit.getStock();
        Stock nextStock = currentStock.subtract(qte);
        produit.updateStock(nextStock);
        return nextStock;
    }
}

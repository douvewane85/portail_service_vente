package com.produit.domain.model;

public record Stock(int value) {
    public Stock {
        if (value < 0) {
            throw new IllegalArgumentException("Le stock ne peut pas être négatif");
        }
    }
    
    public Stock add(int quantity) {
        return new Stock(this.value + quantity);
    }
    
    public Stock subtract(int quantity) {
        if (this.value < quantity) {
            throw new IllegalArgumentException("Stock insuffisant");
        }
        return new Stock(this.value - quantity);
    }
}

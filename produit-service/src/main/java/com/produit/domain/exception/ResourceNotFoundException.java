package com.produit.domain.exception;

public class ResourceNotFoundException extends DomainException {
    public ResourceNotFoundException(String resource, String field, Object value) {
        super(String.format("%s non trouvé avec %s : '%s'", resource, field, value));
    }
}

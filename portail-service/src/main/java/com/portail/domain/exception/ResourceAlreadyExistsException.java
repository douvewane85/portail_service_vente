package com.portail.domain.exception;

public class ResourceAlreadyExistsException extends DomainException {
    public ResourceAlreadyExistsException(String resource, String field, Object value) {
        super(String.format("%s existe déjà avec %s : '%s'", resource, field, value));
    }
}

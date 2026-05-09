package com.produit.infrastructure.feign;

import com.produit.domain.exception.ForbiddenException;
import com.produit.domain.exception.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        int status = response.status();
        if (status == 401) return new UnauthorizedException("Authentification requise");
        if (status == 403) return new ForbiddenException("Accès refusé");
        return defaultErrorDecoder.decode(methodKey, response);
    }
}

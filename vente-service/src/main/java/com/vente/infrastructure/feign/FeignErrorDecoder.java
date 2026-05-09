package com.vente.infrastructure.feign;

import com.vente.domain.exception.ForbiddenException;
import com.vente.domain.exception.ServiceUnavailableException;
import com.vente.domain.exception.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        int status = response.status();

        if (status == 401) {
            return new UnauthorizedException("Authentification requise pour accéder au portail-service");
        } else if (status == 403) {
            return new ForbiddenException("Accès refusé par le portail-service");
        } else if (status >= 500) {
            return new ServiceUnavailableException("Le portail-service est temporairement indisponible");
        }

        return defaultErrorDecoder.decode(methodKey, response);
    }
}

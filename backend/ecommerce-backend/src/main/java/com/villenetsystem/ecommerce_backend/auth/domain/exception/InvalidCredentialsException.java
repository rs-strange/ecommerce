package com.villenetsystem.ecommerce_backend.auth.domain.exception;

import static com.villenetsystem.ecommerce_backend.auth.domain.exception.ErrorMessages.INVALID_CREDENTIALS;

public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException(){
        super(INVALID_CREDENTIALS);
    }

}

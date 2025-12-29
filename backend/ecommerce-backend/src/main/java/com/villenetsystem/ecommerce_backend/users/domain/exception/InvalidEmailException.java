package com.villenetsystem.ecommerce_backend.users.domain.exception;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.INVALID_EMAIL;

public class InvalidEmailException extends RuntimeException {


    public InvalidEmailException(String value){
        super(INVALID_EMAIL.concat(value));
    }

}

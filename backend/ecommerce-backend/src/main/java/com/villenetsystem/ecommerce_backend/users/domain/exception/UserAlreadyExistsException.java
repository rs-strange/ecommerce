package com.villenetsystem.ecommerce_backend.users.domain.exception;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.USER_ALREADY_EXISTS;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String value) {
        super(USER_ALREADY_EXISTS.concat(value));
    }



}

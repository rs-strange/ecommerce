package com.villenetsystem.ecommerce_backend.users.domain.exception;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.INVALID_USER_ID;

public class InvalidUserIdException extends RuntimeException{
    public InvalidUserIdException(String id) {
        super(INVALID_USER_ID.concat(id));
    }
}

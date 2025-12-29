package com.villenetsystem.ecommerce_backend.users.domain.exception;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.USER_NOT_FOUND;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String id) {
        super(USER_NOT_FOUND.concat(id));
    }
}

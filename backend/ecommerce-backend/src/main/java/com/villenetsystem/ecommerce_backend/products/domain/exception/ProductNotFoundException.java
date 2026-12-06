package com.villenetsystem.ecommerce_backend.products.domain.exception;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.PRODUCT_NOT_FOUND;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException(String id) {
        super(PRODUCT_NOT_FOUND.concat(id));
    }
}

package com.villenetsystem.ecommerce_backend.products.domain.exception;

import static com.villenetsystem.ecommerce_backend.users.application.constants.ErrorMessages.PRODUCT_DELETED_ERROR;

public class ProductDeletedException extends RuntimeException {

    public ProductDeletedException(String productId) {
        super(PRODUCT_DELETED_ERROR.concat(productId));
    }

}

package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GetProductByIdUseCase {

    Logger logger = LoggerFactory.getLogger(GetProductByIdUseCase.class);

    private final ProductRepository productRepository;

    public GetProductByIdUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product execute(String id){
        logger.info("Getting product by id : {}", id);

        ProductId productId = ProductId.from(UUID.fromString(id));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.validateVisible();

        return product;
    }
}

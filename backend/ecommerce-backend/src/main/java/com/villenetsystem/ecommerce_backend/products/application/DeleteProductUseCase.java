package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

public class DeleteProductUseCase {

    private static final Logger logger =
            LoggerFactory.getLogger(DeleteProductUseCase.class);

    private final ProductRepository productRepository;

    public DeleteProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void execute(String id) {
        logger.info("Deleting product with id: {}", id);

        ProductId productId = ProductId.from(UUID.fromString(id));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.delete(); // soft delete (dominio manda)

        logger.info("Product {} marked as deleted", id);
    }
}

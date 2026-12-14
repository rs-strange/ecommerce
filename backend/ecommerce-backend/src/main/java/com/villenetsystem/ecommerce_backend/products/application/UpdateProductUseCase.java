package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.*;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.UUID;

public class UpdateProductUseCase {

    Logger logger = LoggerFactory.getLogger(UpdateProductUseCase.class);

    private final ProductRepository productRepository;

    public UpdateProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void execute(String id, String name, BigDecimal price, int stock, ProductStatus status) {
        logger.info("Updating product : {} ...", name);

        ProductId productId = ProductId.from(UUID.fromString(id));
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.validateVisible();

        product.update(
                ProductName.from(name),
                ProductPrice.from(price),
                ProductStock.from(stock),
                status
        );
        productRepository.save(product);
        logger.info("update product successfully");
    }

}

package com.villenetsystem.ecommerce_backend.products.application;

import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class CreateProductUseCase {

    Logger logger = LoggerFactory.getLogger(CreateProductUseCase.class);

    private final ProductRepository productRepository;

    public CreateProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String execute(String name, BigDecimal price, int stock) {
        logger.info("Creating product with name: {}, price: {}, stock: {}", name, price, stock);
        Product product = Product.create(name, price, stock);
        productRepository.save(product);
        return product.getId().toString();
    }

}

package com.villenetsystem.ecommerce_backend.products.application;


import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class GetProductsUseCase {

    Logger logger = LoggerFactory.getLogger(GetProductsUseCase.class);

    private final ProductRepository productRepository;

    public GetProductsUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> execute() {
        logger.info("Getting all visible products ...");
        return productRepository.findByStatusNot(ProductStatus.DELETED);

    }

}

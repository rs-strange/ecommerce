package com.villenetsystem.ecommerce_backend.products.application;


import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;

import java.util.List;


public class GetProductsUseCase {

    private final ProductRepository productRepository;

    public GetProductsUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> execute() {
        return productRepository.findAll();
    }

}

package com.villenetsystem.ecommerce_backend.products.infrastructure.config;

import com.villenetsystem.ecommerce_backend.products.application.*;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductConfig {

    @Bean
    public CreateProductUseCase createProductUseCase(
            ProductRepository productRepository
    ) {
        return new CreateProductUseCase(productRepository);
    }

    @Bean
    public GetProductsUseCase getProductsUseCase(
            ProductRepository productRepository
    ) {
        return new GetProductsUseCase(productRepository);
    }

    @Bean
    public GetProductByIdUseCase getProductByIdUseCase(
            ProductRepository productRepository
    ) {
        return new GetProductByIdUseCase(productRepository);
    }

    @Bean
    public UpdateProductUseCase updateProductUseCase(
            ProductRepository productRepository
    ) {
        return new UpdateProductUseCase(productRepository);
    }

    @Bean
    public DeleteProductUseCase deleteProductService(
            ProductRepository productRepository
    ) {
        return new DeleteProductUseCase(productRepository);
    }
}

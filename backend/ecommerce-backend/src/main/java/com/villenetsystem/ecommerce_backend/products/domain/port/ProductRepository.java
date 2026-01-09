package com.villenetsystem.ecommerce_backend.products.domain.port;

import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    void save(Product product);

    Optional<Product> findById(ProductId id);

    List<Product> findAllActive();

    void deleteById(ProductId id);

    List<Product> findAll();
}

package com.villenetsystem.ecommerce_backend.products.infrastructure.persistence.repository;

import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.infrastructure.persistence.entity.ProductEntity;
import com.villenetsystem.ecommerce_backend.products.application.persistence.repository.SpringDataProductRepository;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaProductRepository implements ProductRepository {

    private final SpringDataProductRepository repository;

    public JpaProductRepository(SpringDataProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Product> findById(ProductId id) {
        return repository.findById(id.value())
                .map(ProductEntity::toDomain);
    }

    @Override
    public void save(Product product) {
        repository.save(ProductEntity.from(product));
    }

    /* 🟢 SOLO NO ELIMINADOS */
    @Override
    public List<Product> findByStatusNot(ProductStatus status) {
        return repository.findByStatusNot(status)
                .stream()
                .map(ProductEntity::toDomain)
                .toList();
    }
}

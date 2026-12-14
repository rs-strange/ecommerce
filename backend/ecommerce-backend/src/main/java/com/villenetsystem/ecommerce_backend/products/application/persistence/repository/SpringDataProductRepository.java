package com.villenetsystem.ecommerce_backend.products.application.persistence.repository;

import com.villenetsystem.ecommerce_backend.products.domain.model.ProductStatus;
import com.villenetsystem.ecommerce_backend.products.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SpringDataProductRepository extends JpaRepository<ProductEntity, UUID> {

    List<ProductEntity> findByStatusNot(ProductStatus status);

}

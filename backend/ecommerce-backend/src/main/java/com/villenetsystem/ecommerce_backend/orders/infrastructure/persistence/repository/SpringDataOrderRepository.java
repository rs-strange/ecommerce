package com.villenetsystem.ecommerce_backend.orders.infrastructure.persistence.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.villenetsystem.ecommerce_backend.orders.infrastructure.persistence.entity.OrderEntity;

@Repository
public interface SpringDataOrderRepository
        extends JpaRepository<OrderEntity, UUID> {
}
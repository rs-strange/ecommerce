package com.villenetsystem.ecommerce_backend.orders.infrastructure.persistence.repository;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.villenetsystem.ecommerce_backend.orders.domain.model.Order;
import com.villenetsystem.ecommerce_backend.orders.domain.port.OrderRepository;
import com.villenetsystem.ecommerce_backend.orders.infrastructure.persistence.entity.OrderEntity;



@Repository
public class JpaOrderRepositoryAdapter implements OrderRepository {

    private final SpringDataOrderRepository repository;

    public JpaOrderRepositoryAdapter(
            SpringDataOrderRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void save(Order order) {
        repository.save(OrderEntity.from(order));
    }
}
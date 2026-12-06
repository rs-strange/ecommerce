package com.villenetsystem.ecommerce_backend.orders.domain.port;

import com.villenetsystem.ecommerce_backend.orders.domain.model.Order;

public interface OrderRepository {

    void save(Order order);

}

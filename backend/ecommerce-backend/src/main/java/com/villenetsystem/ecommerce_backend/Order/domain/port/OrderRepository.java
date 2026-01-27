package com.villenetsystem.ecommerce_backend.Order.domain.port;

import com.villenetsystem.ecommerce_backend.Order.domain.model.Order;

public interface OrderRepository {

    void save(Order order);

}

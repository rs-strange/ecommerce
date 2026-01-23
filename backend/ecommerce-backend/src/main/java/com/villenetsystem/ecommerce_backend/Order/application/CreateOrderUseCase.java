package com.villenetsystem.ecommerce_backend.Order.application;

import com.villenetsystem.ecommerce_backend.Order.application.command.CreateOrderItemCommand;
import com.villenetsystem.ecommerce_backend.Order.domain.model.Order;
import com.villenetsystem.ecommerce_backend.Order.domain.model.OrderItem;
import com.villenetsystem.ecommerce_backend.Order.domain.port.OrderRepository;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CreateOrderUseCase {

    private final ProductRepository productRepository;

    private final OrderRepository orderRepository;
    public CreateOrderUseCase(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public String execute(UserId userId, List<CreateOrderItemCommand> items) {

        List<OrderItem> orderItems = items.stream()
                .map(item -> {
                   Product product = productRepository.findById(ProductId.from(item.productId()))
                            .orElseThrow(() -> new ProductNotFoundException(item.productId()));

                   product.validateVisible();
                   product.removeStock(item.quantity());

                   return new OrderItem(
                           product.getId(),
                           item.quantity(),
                           product.getPrice().value()
                   );
                }).toList();

        Order order = Order.create(userId, orderItems);
        order.confirm();

        orderRepository.save(order);

        return order.getId().value();
    }
}

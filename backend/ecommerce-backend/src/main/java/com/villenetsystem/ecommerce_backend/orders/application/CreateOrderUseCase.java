package com.villenetsystem.ecommerce_backend.orders.application;

import com.villenetsystem.ecommerce_backend.orders.application.command.CreateOrderItemCommand;
import com.villenetsystem.ecommerce_backend.orders.domain.model.Order;
import com.villenetsystem.ecommerce_backend.orders.domain.model.OrderItem;
import com.villenetsystem.ecommerce_backend.orders.domain.port.OrderRepository;
import com.villenetsystem.ecommerce_backend.products.domain.exception.ProductNotFoundException;
import com.villenetsystem.ecommerce_backend.products.domain.model.Product;
import com.villenetsystem.ecommerce_backend.products.domain.model.ProductId;
import com.villenetsystem.ecommerce_backend.products.domain.port.ProductRepository;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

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

                    ProductId productId = ProductId.from(UUID.fromString(item.productId()));

                   Product product = productRepository.findById(productId)
                            .orElseThrow(() -> new ProductNotFoundException(item.productId()));

                   product.validateVisible();
                   product.removeStock(item.quantity());

                   return new OrderItem(product.getId(),
                           item.quantity(),
                           product.getPrice().value()
                                       );
                }).toList();

        Order order = Order.create(userId, orderItems);
        order.confirm();

        orderRepository.save(order);

        return order.getId().value().toString();
    }
}

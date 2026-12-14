package com.villenetsystem.ecommerce_backend.orders.infrastructure.controller;

import com.villenetsystem.ecommerce_backend.orders.application.CreateOrderUseCase;
import com.villenetsystem.ecommerce_backend.orders.application.command.CreateOrderItemCommand;
import com.villenetsystem.ecommerce_backend.orders.infrastructure.controller.dto.CreateOrderRequest;
import com.villenetsystem.ecommerce_backend.orders.infrastructure.controller.dto.CreateOrderResponse;
import com.villenetsystem.ecommerce_backend.auth.infrastructure.security.user.AuthenticatedUser;
import com.villenetsystem.ecommerce_backend.users.domain.model.UserId;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    public OrderController(CreateOrderUseCase createOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<CreateOrderResponse> create(
        @AuthenticationPrincipal AuthenticatedUser user,
                @Valid @RequestBody CreateOrderRequest request){

        List<CreateOrderItemCommand> commands =
                request.items().stream()
                        .map(item -> new CreateOrderItemCommand(
                                item.productId(),
                                item.quantity()
                        ))
                        .toList();

                        UserId userId = UserId.from(user.getId());

        String orderId = createOrderUseCase.execute(
                userId,
                commands
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreateOrderResponse(orderId));

    }

}

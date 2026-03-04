package com.learnspace.shopify.order;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class OrderService {
    private static final BigDecimal UNIT_PRICE = new BigDecimal("49.99");

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderEntity place(Long userId, PlaceOrderRequest request) {
        OrderEntity order = new OrderEntity(
                userId,
                request.sku(),
                request.quantity(),
                UNIT_PRICE.multiply(BigDecimal.valueOf(request.quantity())),
                OrderStatus.CREATED,
                Instant.now()
        );
        return orderRepository.save(order);
    }

    @Transactional()
    public List<OrderEntity> allOrders() {
        return orderRepository.findAll();
    }
}

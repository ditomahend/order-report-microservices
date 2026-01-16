package com.creedx.order_service.service;

import com.creedx.order_service.dto.order.OrderRequestDto;
import com.creedx.order_service.dto.order.OrderResponseDto;
import com.creedx.order_service.entity.Order;
import com.creedx.order_service.entity.OrderItem;
import com.creedx.order_service.entity.Product;
import com.creedx.order_service.repository.OrderItemRepository;
import com.creedx.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderSerivce {

    private final ProductService productService;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderResponseDto createOrder(OrderRequestDto request) {

        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("CREATED");

        Order savedOrder = orderRepository.save(order);

        List<OrderItem> items = request.getItems().stream()
                .map(dto -> {
                    Product product = productService.getById(dto.getProductId());

                    if (product.getStock() < dto.getQty()) {
                        throw new RuntimeException("Stock not enough");
                    }

                    OrderItem item = new OrderItem();
                    item.setOrderId(savedOrder.getId());
                    item.setProductId(product.getId());
                    item.setQty(dto.getQty());
                    item.setPrice(product.getPrice());

                    return item;
                })
                .toList();

        orderItemRepository.saveAll(items);

        BigDecimal totalAmount = calculateTotal(items);

        return new OrderResponseDto(
                savedOrder.getId(),
                totalAmount,
                savedOrder.getStatus()
        );
    }

    private BigDecimal calculateTotal(List<OrderItem> items) {
        return items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQty())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

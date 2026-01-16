package com.creedx.order_service.dto.order;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDto {
    private Long customerId;
    private List<OrderItemRequestDto> items;
}

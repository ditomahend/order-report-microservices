package com.creedx.order_service.dto.order;

import lombok.Data;

@Data
public class OrderItemRequestDto {
    private Long productId;
    private Integer qty;
}

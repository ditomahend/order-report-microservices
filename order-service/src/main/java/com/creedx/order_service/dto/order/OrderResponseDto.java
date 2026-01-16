package com.creedx.order_service.dto.order;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderResponseDto {
    private Long orderId;
    private BigDecimal totalAmount;
    private String status;
}

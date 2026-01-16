package com.creedx.report_service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "order_item")
public class OrderItem {

    @Id
    private Long id;

    private Long orderId;
    private Long productId;
    private Integer qty;
    private BigDecimal price;
}

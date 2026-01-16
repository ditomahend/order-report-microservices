package com.creedx.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ProductReportDto {

    private Long productId;
    private String productName;
    private Long totalSold;
    private BigDecimal revenue;
}

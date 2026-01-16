package com.creedx.report_service.dto;

import java.math.BigDecimal;

public interface TopProductProjection {

    Long getProductId();

    String getProductName();

    Long getTotalSold();

    BigDecimal getRevenue();
}

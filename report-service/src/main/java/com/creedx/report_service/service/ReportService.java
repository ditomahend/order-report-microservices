package com.creedx.report_service.service;

import com.creedx.report_service.dto.ProductReportDto;
import com.creedx.report_service.dto.TopProductProjection;
import com.creedx.report_service.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderItemRepository orderItemRepository;

    public List<TopProductProjection> getTopProduct() {
        return orderItemRepository.findTopProducts();
    }
}

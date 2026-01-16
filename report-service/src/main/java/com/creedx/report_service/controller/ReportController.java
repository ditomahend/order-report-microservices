package com.creedx.report_service.controller;

import com.creedx.report_service.dto.ProductReportDto;
import com.creedx.report_service.dto.TopProductProjection;
import com.creedx.report_service.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductProjection>> getTopProduct() {
        return ResponseEntity.ok(reportService.getTopProduct());
    }
}

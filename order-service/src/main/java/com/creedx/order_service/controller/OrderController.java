package com.creedx.order_service.controller;

import com.creedx.order_service.dto.order.OrderRequestDto;
import com.creedx.order_service.dto.order.OrderResponseDto;
import com.creedx.order_service.service.OrderSerivce;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderSerivce orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDto> create(
            @RequestBody OrderRequestDto request) {

        return ResponseEntity.ok(orderService.createOrder(request));
    }
}

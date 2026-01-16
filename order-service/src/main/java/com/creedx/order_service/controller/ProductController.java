package com.creedx.order_service.controller;

import com.creedx.order_service.dto.product.ProductRequestDto;
import com.creedx.order_service.dto.product.ProductResponseDto;
import com.creedx.order_service.entity.Product;
import com.creedx.order_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> create(
            @RequestBody ProductRequestDto request) {

        return ResponseEntity.ok(productService.create(request));
    }


}

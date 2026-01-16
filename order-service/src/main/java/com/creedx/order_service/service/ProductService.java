package com.creedx.order_service.service;

import com.creedx.order_service.dto.product.ProductRequestDto;
import com.creedx.order_service.dto.product.ProductResponseDto;
import com.creedx.order_service.entity.Product;
import com.creedx.order_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponseDto create(ProductRequestDto request) {

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        Product saved = productRepository.save(product);

        return new ProductResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getPrice(),
                saved.getStock()
        );
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getByIdIn(List<Long> ids){
        return productRepository.findByIdIn(ids);
    }
}

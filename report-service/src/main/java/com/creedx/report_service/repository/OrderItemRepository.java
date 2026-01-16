package com.creedx.report_service.repository;

import com.creedx.report_service.dto.TopProductProjection;
import com.creedx.report_service.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query(value = """
        SELECT 
            p.id AS productId,
            p.name AS productName,
            SUM(oi.qty) AS totalSold,
            SUM(oi.qty * oi.price) AS revenue
        FROM order_item oi
        JOIN product p ON p.id = oi.product_id
        GROUP BY p.id, p.name
        ORDER BY revenue DESC
        """, nativeQuery = true)
    List<TopProductProjection> findTopProducts();
}

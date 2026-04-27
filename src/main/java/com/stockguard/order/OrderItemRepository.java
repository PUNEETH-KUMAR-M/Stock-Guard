package com.stockguard.order;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);

    @Query("""
           select oi.product.name, sum(oi.quantity)
           from OrderItem oi
           group by oi.product.id, oi.product.name
           order by sum(oi.quantity) desc
           """)
    List<Object[]> topSellingProducts();
}

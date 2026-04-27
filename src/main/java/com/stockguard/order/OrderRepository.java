package com.stockguard.order;

import com.stockguard.common.enums.OrderStatus;
import com.stockguard.common.enums.PaymentMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumber(String orderNumber);
    long countByPlacedIpAndCreatedAtBetween(String placedIp, LocalDateTime start, LocalDateTime end);
    long countByCustomerIdAndPaymentModeAndStatus(Long customerId, PaymentMode paymentMode, OrderStatus status);
    long countByCustomerIdAndCreatedAtBetween(Long customerId, LocalDateTime start, LocalDateTime end);

    @Query("""
           select o.warehouse.id, count(o.id)
           from Order o
           where o.status = com.stockguard.common.enums.OrderStatus.DELIVERED
           group by o.warehouse.id
           """)
    List<Object[]> countDeliveredByWarehouse();

    @Query("""
            select function('date_format', o.createdAt, '%Y-%m'), count(o.id)
            from Order o
            group by function('date_format', o.createdAt, '%Y-%m')
            order by function('date_format', o.createdAt, '%Y-%m')
            """)
    List<Object[]> monthlyOrderCount();
}

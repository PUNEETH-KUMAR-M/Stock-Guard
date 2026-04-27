package com.stockguard.order;

import com.stockguard.common.enums.ReturnStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReturnRequestRepository extends JpaRepository<ReturnRequest, Long> {
    long countByCustomerId(Long customerId);
    long countByCustomerIdAndStatus(Long customerId, ReturnStatus status);
}

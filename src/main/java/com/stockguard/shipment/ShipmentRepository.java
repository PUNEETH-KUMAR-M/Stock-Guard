package com.stockguard.shipment;

import com.stockguard.common.enums.ShipmentStatus;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
    List<Shipment> findByStatusAndExpectedDateBefore(ShipmentStatus status, LocalDate date);

    @Query("""
            select s.warehouse.name, count(s.id)
            from Shipment s
            where s.status = com.stockguard.common.enums.ShipmentStatus.IN_TRANSIT
            and s.expectedDate < current date
            group by s.warehouse.id, s.warehouse.name
            """)
    List<Object[]> warehouseDelayReport();
}

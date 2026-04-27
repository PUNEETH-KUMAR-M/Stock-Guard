package com.stockguard.analytics;

import com.stockguard.common.enums.AlertType;
import com.stockguard.fraud.FraudLogRepository;
import com.stockguard.inventory.AlertRepository;
import com.stockguard.order.OrderItemRepository;
import com.stockguard.order.OrderRepository;
import com.stockguard.shipment.ShipmentRepository;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final OrderItemRepository orderItemRepository;
    private final ShipmentRepository shipmentRepository;
    private final FraudLogRepository fraudLogRepository;
    private final AlertRepository alertRepository;
    private final OrderRepository orderRepository;

    public List<Map<String, Object>> topProducts() {
        return orderItemRepository.topSellingProducts().stream()
                .limit(10)
                .map(row -> Map.of("productName", row[0], "totalQuantity", row[1]))
                .toList();
    }

    public List<Map<String, Object>> delayReport() {
        return shipmentRepository.warehouseDelayReport().stream()
                .map(row -> Map.of("warehouse", row[0], "delayedShipments", row[1]))
                .toList();
    }

    public Map<String, Object> fraudSummary() {
        Object[] summary = fraudLogRepository.fraudSummary();
        return Map.of(
                "fraudEvents", summary[0] == null ? 0L : summary[0],
                "totalRiskScore", summary[1] == null ? 0L : summary[1],
                "fraudAlerts", alertRepository.findByType(AlertType.FRAUD).size()
        );
    }

    public List<Map<String, Object>> monthlyOrders() {
        return orderRepository.monthlyOrderCount().stream()
                .map(row -> Map.of("month", row[0], "ordersCount", row[1]))
                .toList();
    }
}

package com.stockguard.shipment;

import com.stockguard.common.enums.AlertType;
import com.stockguard.common.enums.OrderStatus;
import com.stockguard.common.enums.ShipmentStatus;
import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.inventory.Alert;
import com.stockguard.inventory.AlertRepository;
import com.stockguard.order.Order;
import com.stockguard.order.OrderRepository;
import com.stockguard.shipment.ShipmentDtos.ShipmentRequest;
import com.stockguard.shipment.ShipmentDtos.ShipmentResponse;
import com.stockguard.shipment.ShipmentDtos.ShipmentStatusRequest;
import com.stockguard.warehouse.Warehouse;
import com.stockguard.warehouse.WarehouseRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ShipmentService {
    private final ShipmentRepository shipmentRepository;
    private final OrderRepository orderRepository;
    private final WarehouseRepository warehouseRepository;
    private final AlertRepository alertRepository;

    @Transactional
    public ShipmentResponse create(ShipmentRequest request) {
        Order order = orderRepository.findById(request.orderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        Warehouse warehouse = warehouseRepository.findById(request.warehouseId())
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
        Shipment shipment = new Shipment();
        shipment.setOrder(order);
        shipment.setWarehouse(warehouse);
        shipment.setCourierName(request.courierName());
        shipment.setTrackingNumber(request.trackingNumber());
        shipment.setExpectedDate(request.expectedDate());
        order.setStatus(OrderStatus.SHIPPED);
        orderRepository.save(order);
        return toResponse(shipmentRepository.save(shipment));
    }

    @Transactional
    public ShipmentResponse updateStatus(Long id, ShipmentStatusRequest request) {
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found"));
        shipment.setStatus(request.status());
        if (request.status() == ShipmentStatus.DELIVERED) {
            shipment.setDeliveredDate(request.deliveredDate() != null ? request.deliveredDate() : LocalDate.now());
            Order order = shipment.getOrder();
            order.setStatus(OrderStatus.DELIVERED);
            orderRepository.save(order);
        }
        return toResponse(shipmentRepository.save(shipment));
    }

    @Transactional
    public void createDelayAlerts() {
        List<Shipment> delayed = shipmentRepository.findByStatusAndExpectedDateBefore(ShipmentStatus.IN_TRANSIT, LocalDate.now());
        for (Shipment s : delayed) {
            Alert alert = new Alert();
            alert.setType(AlertType.DELAY);
            alert.setMessage("Shipment delayed: " + s.getTrackingNumber());
            alertRepository.save(alert);
        }
    }

    public List<ShipmentResponse> list() {
        return shipmentRepository.findAll().stream().map(this::toResponse).toList();
    }

    private ShipmentResponse toResponse(Shipment shipment) {
        return new ShipmentResponse(
                shipment.getId(), shipment.getOrder().getId(), shipment.getWarehouse().getId(),
                shipment.getCourierName(), shipment.getTrackingNumber(), shipment.getStatus(),
                shipment.getExpectedDate(), shipment.getDeliveredDate());
    }
}

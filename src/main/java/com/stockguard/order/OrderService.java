package com.stockguard.order;

import com.stockguard.common.enums.OrderStatus;
import com.stockguard.common.exception.BadRequestException;
import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.fraud.FraudService;
import com.stockguard.inventory.Inventory;
import com.stockguard.inventory.InventoryRepository;
import com.stockguard.inventory.InventoryService;
import com.stockguard.order.OrderDtos.CreateOrderRequest;
import com.stockguard.order.OrderDtos.ItemRequest;
import com.stockguard.order.OrderDtos.OrderResponse;
import com.stockguard.product.Product;
import com.stockguard.product.ProductRepository;
import com.stockguard.warehouse.Warehouse;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final InventoryService inventoryService;
    private final FraudService fraudService;

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Warehouse selectedWarehouse = selectWarehouse(request.items());
        Order order = new Order();
        order.setOrderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setCustomer(customer);
        order.setWarehouse(selectedWarehouse);
        order.setPaymentMode(request.paymentMode());
        order.setPlacedIp(request.placedIp());
        order = orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;
        for (ItemRequest item : request.items()) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
            inventoryService.reserveStock(new com.stockguard.inventory.InventoryDtos.StockRequest(
                    selectedWarehouse.getId(), product.getId(), item.quantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(item.quantity());
            orderItem.setUnitPrice(product.getPrice());
            orderItem.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(item.quantity())));
            orderItemRepository.save(orderItem);
            total = total.add(orderItem.getTotalPrice());
        }
        order.setTotalAmount(total);
        int riskScore = fraudService.evaluateRiskScore(order);
        order.setRiskScore(riskScore);
        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse cancelOrder(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new BadRequestException("Order is already cancelled");
        }
        List<OrderItem> items = orderItemRepository.findByOrderId(id);
        for (OrderItem item : items) {
            inventoryService.releaseReservedStock(
                    order.getWarehouse().getId(), item.getProduct().getId(), item.getQuantity());
        }
        order.setStatus(OrderStatus.CANCELLED);
        return toResponse(orderRepository.save(order));
    }

    public List<OrderResponse> list() {
        return orderRepository.findAll().stream().map(this::toResponse).toList();
    }

    private Warehouse selectWarehouse(List<ItemRequest> items) {
        return items.stream()
                .flatMap(item -> inventoryRepository.findByProductId(item.productId()).stream())
                .filter(inv -> inv.getAvailableQty() > 0)
                .max(Comparator.comparingInt(Inventory::getAvailableQty))
                .map(Inventory::getWarehouse)
                .orElseThrow(() -> new BadRequestException("No warehouse has available stock"));
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(), order.getOrderNumber(), order.getCustomer().getId(), order.getWarehouse().getId(),
                order.getStatus(), order.getPaymentMode(), order.getTotalAmount(), order.getRiskScore());
    }
}

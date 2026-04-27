package com.stockguard.order;

import com.stockguard.audit.AuditLog;
import com.stockguard.audit.AuditLogRepository;
import com.stockguard.common.enums.ReturnStatus;
import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.inventory.InventoryService;
import com.stockguard.order.ReturnDtos.ReturnDecisionDto;
import com.stockguard.order.ReturnDtos.ReturnRequestDto;
import com.stockguard.order.ReturnDtos.ReturnResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReturnService {
    private final ReturnRequestRepository returnRequestRepository;
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final OrderItemRepository orderItemRepository;
    private final InventoryService inventoryService;
    private final AuditLogRepository auditLogRepository;

    @Transactional
    public ReturnResponse requestReturn(ReturnRequestDto request) {
        ReturnRequest returnRequest = new ReturnRequest();
        returnRequest.setOrder(orderRepository.findById(request.orderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found")));
        returnRequest.setCustomer(customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found")));
        returnRequest.setReason(request.reason());
        returnRequest.setRefundAmount(request.refundAmount());
        return toResponse(returnRequestRepository.save(returnRequest));
    }

    @Transactional
    public ReturnResponse decideReturn(Long id, ReturnDecisionDto request) {
        ReturnRequest returnRequest = returnRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Return request not found"));
        returnRequest.setStatus(request.status());
        if (request.status() == ReturnStatus.APPROVED) {
            List<OrderItem> items = orderItemRepository.findByOrderId(returnRequest.getOrder().getId());
            for (OrderItem item : items) {
                inventoryService.addStock(new com.stockguard.inventory.InventoryDtos.StockRequest(
                        returnRequest.getOrder().getWarehouse().getId(),
                        item.getProduct().getId(),
                        item.getQuantity()));
            }
            AuditLog audit = new AuditLog();
            audit.setAction("REFUND_APPROVED");
            audit.setEntityName("RETURN");
            audit.setEntityId(String.valueOf(returnRequest.getId()));
            audit.setNewValue("Refund " + returnRequest.getRefundAmount());
            auditLogRepository.save(audit);
        }
        return toResponse(returnRequestRepository.save(returnRequest));
    }

    public List<ReturnResponse> list() {
        return returnRequestRepository.findAll().stream().map(this::toResponse).toList();
    }

    private ReturnResponse toResponse(ReturnRequest request) {
        return new ReturnResponse(request.getId(), request.getOrder().getId(), request.getCustomer().getId(),
                request.getReason(), request.getStatus(), request.getRefundAmount());
    }
}

package com.stockguard.order;

import com.stockguard.common.enums.OrderStatus;
import com.stockguard.common.enums.PaymentMode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

public class OrderDtos {
    public record CreateOrderRequest(
            @NotNull Long customerId,
            @NotNull PaymentMode paymentMode,
            @NotBlank String placedIp,
            @NotEmpty List<@Valid ItemRequest> items
    ) {
    }

    public record ItemRequest(@NotNull Long productId, @NotNull @Min(1) Integer quantity) {
    }

    public record OrderResponse(
            Long id,
            String orderNumber,
            Long customerId,
            Long warehouseId,
            OrderStatus status,
            PaymentMode paymentMode,
            BigDecimal totalAmount,
            Integer riskScore
    ) {
    }
}

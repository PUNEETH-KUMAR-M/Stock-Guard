package com.stockguard.order;

import com.stockguard.common.enums.ReturnStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class ReturnDtos {
    public record ReturnRequestDto(
            @NotNull Long orderId,
            @NotNull Long customerId,
            @NotBlank String reason,
            @NotNull @DecimalMin("0.0") BigDecimal refundAmount
    ) {
    }

    public record ReturnDecisionDto(@NotNull ReturnStatus status) {
    }

    public record ReturnResponse(
            Long id,
            Long orderId,
            Long customerId,
            String reason,
            ReturnStatus status,
            BigDecimal refundAmount
    ) {
    }
}

package com.stockguard.shipment;

import com.stockguard.common.enums.ShipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ShipmentDtos {
    public record ShipmentRequest(
            @NotNull Long orderId,
            @NotNull Long warehouseId,
            @NotBlank String courierName,
            @NotBlank String trackingNumber,
            @NotNull LocalDate expectedDate
    ) {
    }

    public record ShipmentStatusRequest(@NotNull ShipmentStatus status, LocalDate deliveredDate) {
    }

    public record ShipmentResponse(
            Long id,
            Long orderId,
            Long warehouseId,
            String courierName,
            String trackingNumber,
            ShipmentStatus status,
            LocalDate expectedDate,
            LocalDate deliveredDate
    ) {
    }
}

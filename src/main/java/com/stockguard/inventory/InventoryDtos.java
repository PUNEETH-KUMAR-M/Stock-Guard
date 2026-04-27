package com.stockguard.inventory;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class InventoryDtos {
    public record StockRequest(
            @NotNull Long warehouseId,
            @NotNull Long productId,
            @NotNull @Min(1) Integer quantity
    ) {
    }

    public record InventoryResponse(
            Long id,
            Long warehouseId,
            Long productId,
            Integer availableQty,
            Integer reservedQty,
            Integer damagedQty
    ) {
    }
}

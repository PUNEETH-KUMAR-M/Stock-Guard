package com.stockguard.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class ProductDtos {
    public record ProductRequest(
            @NotBlank String sku,
            @NotBlank String name,
            String category,
            String brand,
            @NotNull @DecimalMin("0.0") BigDecimal price,
            @DecimalMin("0.0") BigDecimal weight,
            @NotNull @Min(0) Integer reorderLevel
    ) {
    }

    public record ProductResponse(
            Long id,
            String sku,
            String name,
            String category,
            String brand,
            BigDecimal price,
            BigDecimal weight,
            Integer reorderLevel,
            boolean active
    ) {
    }
}

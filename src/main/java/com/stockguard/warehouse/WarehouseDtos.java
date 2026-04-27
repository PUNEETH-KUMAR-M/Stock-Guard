package com.stockguard.warehouse;

import jakarta.validation.constraints.NotBlank;

public class WarehouseDtos {
    public record WarehouseRequest(
            @NotBlank String name,
            @NotBlank String city,
            @NotBlank String state,
            @NotBlank String pincode,
            @NotBlank String address
    ) {
    }

    public record WarehouseResponse(
            Long id,
            String name,
            String city,
            String state,
            String pincode,
            String address,
            boolean active
    ) {
    }
}

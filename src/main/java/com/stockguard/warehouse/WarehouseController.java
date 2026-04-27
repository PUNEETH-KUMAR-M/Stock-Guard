package com.stockguard.warehouse;

import com.stockguard.common.dto.ApiResponse;
import com.stockguard.warehouse.WarehouseDtos.WarehouseRequest;
import com.stockguard.warehouse.WarehouseDtos.WarehouseResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {
    private final WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<ApiResponse<WarehouseResponse>> create(@Valid @RequestBody WarehouseRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Warehouse created", warehouseService.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WarehouseResponse>> update(@PathVariable Long id,
                                                                 @Valid @RequestBody WarehouseRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Warehouse updated", warehouseService.update(id, request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<WarehouseResponse>>> list() {
        return ResponseEntity.ok(ApiResponse.ok("Warehouses fetched", warehouseService.list()));
    }
}

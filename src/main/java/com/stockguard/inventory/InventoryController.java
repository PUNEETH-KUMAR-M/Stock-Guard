package com.stockguard.inventory;

import com.stockguard.common.dto.ApiResponse;
import com.stockguard.inventory.InventoryDtos.InventoryResponse;
import com.stockguard.inventory.InventoryDtos.StockRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<InventoryResponse>> addStock(@Valid @RequestBody StockRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Stock added", inventoryService.addStock(request)));
    }

    @PostMapping("/reserve")
    public ResponseEntity<ApiResponse<InventoryResponse>> reserve(@Valid @RequestBody StockRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Stock reserved", inventoryService.reserveStock(request)));
    }
}

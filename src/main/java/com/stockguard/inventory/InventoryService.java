package com.stockguard.inventory;

import com.stockguard.common.enums.AlertType;
import com.stockguard.common.exception.BadRequestException;
import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.inventory.InventoryDtos.InventoryResponse;
import com.stockguard.inventory.InventoryDtos.StockRequest;
import com.stockguard.product.Product;
import com.stockguard.product.ProductRepository;
import com.stockguard.warehouse.Warehouse;
import com.stockguard.warehouse.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final AlertRepository alertRepository;

    @Transactional
    public InventoryResponse addStock(StockRequest request) {
        Inventory inventory = findOrCreate(request.warehouseId(), request.productId());
        inventory.setAvailableQty(inventory.getAvailableQty() + request.quantity());
        return toResponse(inventoryRepository.save(inventory));
    }

    @Transactional
    public InventoryResponse reserveStock(StockRequest request) {
        Inventory inventory = inventoryRepository.findByWarehouseIdAndProductId(request.warehouseId(), request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));
        if (inventory.getAvailableQty() < request.quantity()) {
            throw new BadRequestException("Insufficient stock");
        }
        inventory.setAvailableQty(inventory.getAvailableQty() - request.quantity());
        inventory.setReservedQty(inventory.getReservedQty() + request.quantity());
        checkAndCreateLowStockAlert(inventory);
        return toResponse(inventoryRepository.save(inventory));
    }

    @Transactional
    public void releaseReservedStock(Long warehouseId, Long productId, int qty) {
        Inventory inventory = inventoryRepository.findByWarehouseIdAndProductId(warehouseId, productId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));
        if (inventory.getReservedQty() < qty) {
            throw new BadRequestException("Cannot release more than reserved");
        }
        inventory.setReservedQty(inventory.getReservedQty() - qty);
        inventory.setAvailableQty(inventory.getAvailableQty() + qty);
        inventoryRepository.save(inventory);
    }

    private Inventory findOrCreate(Long warehouseId, Long productId) {
        return inventoryRepository.findByWarehouseIdAndProductId(warehouseId, productId)
                .orElseGet(() -> {
                    Warehouse warehouse = warehouseRepository.findById(warehouseId)
                            .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
                    Product product = productRepository.findById(productId)
                            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
                    Inventory inventory = new Inventory();
                    inventory.setWarehouse(warehouse);
                    inventory.setProduct(product);
                    return inventory;
                });
    }

    private void checkAndCreateLowStockAlert(Inventory inventory) {
        if (inventory.getAvailableQty() <= inventory.getProduct().getReorderLevel()) {
            Alert alert = new Alert();
            alert.setType(AlertType.LOW_STOCK);
            alert.setMessage("Low stock for " + inventory.getProduct().getName() + " at " + inventory.getWarehouse().getName());
            alertRepository.save(alert);
        }
    }

    private InventoryResponse toResponse(Inventory inventory) {
        return new InventoryResponse(inventory.getId(), inventory.getWarehouse().getId(), inventory.getProduct().getId(),
                inventory.getAvailableQty(), inventory.getReservedQty(), inventory.getDamagedQty());
    }
}

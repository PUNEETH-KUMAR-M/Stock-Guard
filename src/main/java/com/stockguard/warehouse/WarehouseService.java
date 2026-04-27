package com.stockguard.warehouse;

import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.warehouse.WarehouseDtos.WarehouseRequest;
import com.stockguard.warehouse.WarehouseDtos.WarehouseResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WarehouseService {
    private final WarehouseRepository warehouseRepository;

    @Transactional
    public WarehouseResponse create(WarehouseRequest request) {
        Warehouse warehouse = mapToEntity(request, new Warehouse());
        return toResponse(warehouseRepository.save(warehouse));
    }

    @Transactional
    public WarehouseResponse update(Long id, WarehouseRequest request) {
        Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
        mapToEntity(request, warehouse);
        return toResponse(warehouseRepository.save(warehouse));
    }

    public List<WarehouseResponse> list() {
        return warehouseRepository.findAll().stream().map(this::toResponse).toList();
    }

    private Warehouse mapToEntity(WarehouseRequest request, Warehouse warehouse) {
        warehouse.setName(request.name());
        warehouse.setCity(request.city());
        warehouse.setState(request.state());
        warehouse.setPincode(request.pincode());
        warehouse.setAddress(request.address());
        return warehouse;
    }

    private WarehouseResponse toResponse(Warehouse warehouse) {
        return new WarehouseResponse(
                warehouse.getId(), warehouse.getName(), warehouse.getCity(), warehouse.getState(),
                warehouse.getPincode(), warehouse.getAddress(), warehouse.isActive());
    }
}

package com.stockguard.shipment;

import com.stockguard.common.dto.ApiResponse;
import com.stockguard.shipment.ShipmentDtos.ShipmentRequest;
import com.stockguard.shipment.ShipmentDtos.ShipmentResponse;
import com.stockguard.shipment.ShipmentDtos.ShipmentStatusRequest;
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
@RequestMapping("/api/shipments")
@RequiredArgsConstructor
public class ShipmentController {
    private final ShipmentService shipmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<ShipmentResponse>> create(@Valid @RequestBody ShipmentRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Shipment assigned", shipmentService.create(request)));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<ShipmentResponse>> updateStatus(@PathVariable Long id,
                                                                      @Valid @RequestBody ShipmentStatusRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Shipment status updated", shipmentService.updateStatus(id, request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ShipmentResponse>>> list() {
        return ResponseEntity.ok(ApiResponse.ok("Shipments fetched", shipmentService.list()));
    }
}

package com.stockguard.analytics;

import com.stockguard.common.dto.ApiResponse;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    @GetMapping("/top-products")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> topProducts() {
        return ResponseEntity.ok(ApiResponse.ok("Top products fetched", analyticsService.topProducts()));
    }

    @GetMapping("/delay-report")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> delayReport() {
        return ResponseEntity.ok(ApiResponse.ok("Delay report fetched", analyticsService.delayReport()));
    }

    @GetMapping("/fraud-summary")
    public ResponseEntity<ApiResponse<Map<String, Object>>> fraudSummary() {
        return ResponseEntity.ok(ApiResponse.ok("Fraud summary fetched", analyticsService.fraudSummary()));
    }

    @GetMapping("/monthly-orders")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> monthlyOrders() {
        return ResponseEntity.ok(ApiResponse.ok("Monthly orders fetched", analyticsService.monthlyOrders()));
    }
}

package com.stockguard.order;

import com.stockguard.common.dto.ApiResponse;
import com.stockguard.order.ReturnDtos.ReturnDecisionDto;
import com.stockguard.order.ReturnDtos.ReturnRequestDto;
import com.stockguard.order.ReturnDtos.ReturnResponse;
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
@RequestMapping("/api/returns")
@RequiredArgsConstructor
public class ReturnController {
    private final ReturnService returnService;

    @PostMapping
    public ResponseEntity<ApiResponse<ReturnResponse>> create(@Valid @RequestBody ReturnRequestDto request) {
        return ResponseEntity.ok(ApiResponse.ok("Return requested", returnService.requestReturn(request)));
    }

    @PutMapping("/{id}/decision")
    public ResponseEntity<ApiResponse<ReturnResponse>> decide(@PathVariable Long id,
                                                              @Valid @RequestBody ReturnDecisionDto request) {
        return ResponseEntity.ok(ApiResponse.ok("Return decision updated", returnService.decideReturn(id, request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReturnResponse>>> list() {
        return ResponseEntity.ok(ApiResponse.ok("Returns fetched", returnService.list()));
    }
}

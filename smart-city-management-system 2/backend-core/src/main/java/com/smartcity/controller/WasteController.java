package com.smartcity.controller;

import com.smartcity.domain.WasteBin;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.service.WasteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/waste")
@Tag(name = "Smart Waste Management", description = "Endpoints for IoT bin fill telemetry and route planning")
public class WasteController {

    private final WasteService wasteService;

    public WasteController(WasteService wasteService) {
        this.wasteService = wasteService;
    }

    @GetMapping("/bins")
    @Operation(summary = "Get all smart waste bins and telemetry levels")
    public ResponseEntity<List<WasteBin>> getAllBins() {
        return ResponseEntity.ok(wasteService.getAllBins());
    }

    @PutMapping("/bins/{id}/telemetry")
    @Operation(summary = "Update smart waste bin fill level telemetry (0-100%)")
    public ResponseEntity<WasteBin> updateTelemetry(@PathVariable Long id, @RequestBody DomainDTOs.UpdateWasteBinRequest request) {
        WasteBin updated = wasteService.updateBinFillLevel(id, request.getFillLevel());
        return ResponseEntity.ok(updated);
    }
}

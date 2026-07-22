package com.smartcity.controller;

import com.smartcity.domain.StreetLightGrid;
import com.smartcity.service.StreetLightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lighting")
@Tag(name = "Smart Street Lighting Grid", description = "Endpoints for street lighting grid management and energy metrics")
public class LightController {

    private final StreetLightService lightService;

    public LightController(StreetLightService lightService) {
        this.lightService = lightService;
    }

    @GetMapping("/grids")
    @Operation(summary = "Get all lighting grids and operational status")
    public ResponseEntity<List<StreetLightGrid>> getAllGrids() {
        return ResponseEntity.ok(lightService.getAllGrids());
    }

    @PutMapping("/grids/{id}/toggle")
    @Operation(summary = "Toggle grid status (ON, OFF, AUTOMATIC, FAULT)")
    public ResponseEntity<StreetLightGrid> toggleGrid(@PathVariable Long id, @RequestParam String status) {
        StreetLightGrid updated = lightService.toggleGridStatus(id, status);
        return ResponseEntity.ok(updated);
    }
}

package com.smartcity.controller;

import com.smartcity.domain.TrafficIntersection;
import com.smartcity.service.TrafficService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/traffic")
@Tag(name = "Smart Traffic Management", description = "Endpoints for signal states, congestion levels, and incidents")
public class TrafficController {

    private final TrafficService trafficService;

    public TrafficController(TrafficService trafficService) {
        this.trafficService = trafficService;
    }

    @GetMapping("/intersections")
    @Operation(summary = "Get all smart traffic intersections & signal states")
    public ResponseEntity<List<TrafficIntersection>> getAllIntersections() {
        return ResponseEntity.ok(trafficService.getAllIntersections());
    }

    @PutMapping("/intersections/{id}")
    @Operation(summary = "Update signal light status (RED, YELLOW, GREEN) & congestion level")
    public ResponseEntity<TrafficIntersection> updateSignal(@PathVariable Long id, @RequestParam(required = false) String signalStatus, @RequestParam(required = false) String congestionLevel) {
        TrafficIntersection updated = trafficService.updateSignal(id, signalStatus, congestionLevel);
        return ResponseEntity.ok(updated);
    }
}

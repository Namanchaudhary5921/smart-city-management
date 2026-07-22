package com.smartcity.controller;

import com.smartcity.domain.EmergencySos;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.service.EmergencyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/emergency")
@Tag(name = "Emergency SOS & Dispatch", description = "Endpoints for triggering high priority SOS alerts and unit dispatching")
public class EmergencyController {

    private final EmergencyService emergencyService;

    public EmergencyController(EmergencyService emergencyService) {
        this.emergencyService = emergencyService;
    }

    @GetMapping("/sos")
    @Operation(summary = "Get all emergency SOS alerts and status")
    public ResponseEntity<List<EmergencySos>> getAllAlerts() {
        return ResponseEntity.ok(emergencyService.getAllEmergencyAlerts());
    }

    @PostMapping("/sos/trigger")
    @Operation(summary = "Trigger immediate Emergency SOS (Medical, Fire, Police, Hazard)")
    public ResponseEntity<EmergencySos> triggerSos(@Valid @RequestBody DomainDTOs.TriggerSosRequest request, Principal principal) {
        String username = principal != null ? principal.getName() : "citizen_alice";
        EmergencySos sos = emergencyService.triggerSos(request, username);
        return ResponseEntity.ok(sos);
    }

    @PutMapping("/sos/{id}/dispatch")
    @Operation(summary = "Dispatch emergency responder unit & update status")
    public ResponseEntity<EmergencySos> dispatchResponder(@PathVariable Long id, @RequestParam String responderUnit, @RequestParam EmergencySos.Status status) {
        EmergencySos updated = emergencyService.dispatchResponder(id, responderUnit, status);
        return ResponseEntity.ok(updated);
    }
}

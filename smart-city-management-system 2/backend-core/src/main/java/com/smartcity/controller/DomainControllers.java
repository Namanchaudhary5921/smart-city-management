package com.smartcity.controller;

import com.smartcity.domain.*;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.repository.*;
import com.smartcity.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/parking")
@Tag(name = "Smart Parking Management", description = "Endpoints for parking lots, slot reservations, and QR tickets")
class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @GetMapping("/lots")
    @Operation(summary = "Get all parking lots and live available spot counts")
    public ResponseEntity<List<ParkingLot>> getAllLots() {
        return ResponseEntity.ok(parkingService.getAllLots());
    }

    @PostMapping("/reserve")
    @Operation(summary = "Reserve a parking slot & generate QR ticket")
    public ResponseEntity<ParkingTicket> reserveSlot(@Valid @RequestBody DomainDTOs.ReserveParkingRequest request, Principal principal) {
        String username = principal != null ? principal.getName() : "citizen_alice";
        ParkingTicket ticket = parkingService.reserveSlot(request, username);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/tickets")
    @Operation(summary = "Get parking tickets issued to current user")
    public ResponseEntity<List<ParkingTicket>> getTickets(Principal principal) {
        String username = principal != null ? principal.getName() : "citizen_alice";
        return ResponseEntity.ok(parkingService.getTicketsByUser(username));
    }
}

@RestController
@RequestMapping("/api/v1/waste")
@Tag(name = "Smart Waste Management", description = "Endpoints for IoT bin fill telemetry and route planning")
class WasteController {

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

@RestController
@RequestMapping("/api/v1/traffic")
@Tag(name = "Smart Traffic Management", description = "Endpoints for signal states, congestion levels, and incidents")
class TrafficController {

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

@RestController
@RequestMapping("/api/v1/emergency")
@Tag(name = "Emergency SOS & Dispatch", description = "Endpoints for triggering high priority SOS alerts and unit dispatching")
class EmergencyController {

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

@RestController
@RequestMapping("/api/v1/lighting")
@Tag(name = "Smart Street Lighting Grid", description = "Endpoints for street lighting grid management and energy metrics")
class LightController {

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

@RestController
@RequestMapping("/api/v1/analytics")
@Tag(name = "Admin Analytics & KPIs", description = "Endpoints for city executive analytics and aggregated KPIs")
class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/summary")
    @Operation(summary = "Get overall smart city performance KPIs and summary metrics")
    public ResponseEntity<DomainDTOs.AnalyticsSummary> getSummary() {
        return ResponseEntity.ok(analyticsService.getSummary());
    }
}

@RestController
@RequestMapping("/api/v1/search")
@Tag(name = "Global Search", description = "Unified search across all municipal services and records")
class SearchController {

    private final ComplaintRepository complaintRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final WasteBinRepository wasteBinRepository;
    private final EmergencySosRepository emergencyRepository;

    public SearchController(ComplaintRepository complaintRepository, ParkingLotRepository parkingLotRepository,
                            WasteBinRepository wasteBinRepository, EmergencySosRepository emergencyRepository) {
        this.complaintRepository = complaintRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.wasteBinRepository = wasteBinRepository;
        this.emergencyRepository = emergencyRepository;
    }

    @GetMapping
    @Operation(summary = "Global search query across complaints, parking, waste, and emergency records")
    public ResponseEntity<DomainDTOs.GlobalSearchResult> globalSearch(@RequestParam String q) {
        List<Complaint> complaints = complaintRepository.findByCategoryContainingIgnoreCaseOrTitleContainingIgnoreCase(q, q);
        List<ParkingLot> parking = parkingLotRepository.findAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(q.toLowerCase()) || p.getLocation().toLowerCase().contains(q.toLowerCase()))
                .toList();
        List<WasteBin> bins = wasteBinRepository.findAll().stream()
                .filter(b -> b.getBinCode().toLowerCase().contains(q.toLowerCase()) || b.getLocation().toLowerCase().contains(q.toLowerCase()))
                .toList();
        List<EmergencySos> sos = emergencyRepository.findAll().stream()
                .filter(e -> e.getSosCode().toLowerCase().contains(q.toLowerCase()) || (e.getDescription() != null && e.getDescription().toLowerCase().contains(q.toLowerCase())))
                .toList();

        return ResponseEntity.ok(new DomainDTOs.GlobalSearchResult(q, complaints, parking, bins, sos));
    }
}

@RestController
@RequestMapping("/api/v1/audit")
@Tag(name = "Enterprise Audit Trail", description = "Endpoints for viewing system audit logs")
class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping("/logs")
    @Operation(summary = "Get top 50 recent audit logs showing user actions and system changes")
    public ResponseEntity<List<AuditLog>> getAuditLogs() {
        return ResponseEntity.ok(auditService.getRecentLogs());
    }
}

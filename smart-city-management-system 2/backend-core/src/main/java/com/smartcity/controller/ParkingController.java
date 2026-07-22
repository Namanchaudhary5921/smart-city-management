package com.smartcity.controller;

import com.smartcity.domain.ParkingLot;
import com.smartcity.domain.ParkingTicket;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.service.ParkingService;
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
public class ParkingController {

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

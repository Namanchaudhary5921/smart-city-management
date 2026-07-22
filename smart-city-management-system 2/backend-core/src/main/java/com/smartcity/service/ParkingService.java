package com.smartcity.service;

import com.smartcity.domain.ParkingLot;
import com.smartcity.domain.ParkingTicket;
import com.smartcity.domain.User;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.repository.ParkingLotRepository;
import com.smartcity.repository.ParkingTicketRepository;
import com.smartcity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ParkingService {

    private final ParkingLotRepository parkingLotRepository;
    private final ParkingTicketRepository parkingTicketRepository;
    private final UserRepository userRepository;
    private final AuditService auditService;

    public ParkingService(ParkingLotRepository parkingLotRepository, ParkingTicketRepository parkingTicketRepository,
                          UserRepository userRepository, AuditService auditService) {
        this.parkingLotRepository = parkingLotRepository;
        this.parkingTicketRepository = parkingTicketRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    public List<ParkingLot> getAllLots() {
        return parkingLotRepository.findAll();
    }

    @Transactional
    public ParkingTicket reserveSlot(DomainDTOs.ReserveParkingRequest request, String username) {
        ParkingLot lot = parkingLotRepository.findById(request.getParkingLotId())
                .orElseThrow(() -> new IllegalArgumentException("Parking Lot not found"));

        if (lot.getAvailableSpots() <= 0) {
            throw new IllegalStateException("Parking Lot is full!");
        }

        lot.setAvailableSpots(lot.getAvailableSpots() - 1);
        parkingLotRepository.save(lot);

        User user = userRepository.findByUsername(username).orElse(null);

        String ticketNumber = "SCT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        int hours = request.getDurationHours() != null ? request.getDurationHours() : 2;
        double totalFee = lot.getHourlyRate() * hours;

        String qrPayload = String.format("{\"ticket\":\"%s\",\"lot\":\"%s\",\"vehicle\":\"%s\",\"validHours\":%d}",
                ticketNumber, lot.getName(), request.getVehicleNumber(), hours);

        ParkingTicket ticket = new ParkingTicket();
        ticket.setTicketNumber(ticketNumber);
        ticket.setQrCodeData(qrPayload);
        ticket.setParkingLot(lot);
        ticket.setVehicleNumber(request.getVehicleNumber());
        ticket.setIssuedTo(user);
        ticket.setStartTime(LocalDateTime.now());
        ticket.setEndTime(LocalDateTime.now().plusHours(hours));
        ticket.setFee(totalFee);
        ticket.setStatus("ACTIVE");

        ParkingTicket savedTicket = parkingTicketRepository.save(ticket);

        auditService.log(
                username != null ? username : "CITIZEN",
                "ROLE_CITIZEN",
                "PARKING_RESERVE",
                "ParkingTicket",
                savedTicket.getId().toString(),
                "Reserved spot at " + lot.getName() + " for vehicle: " + request.getVehicleNumber(),
                "127.0.0.1"
        );

        return savedTicket;
    }

    public List<ParkingTicket> getTicketsByUser(String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return List.of();
        return parkingTicketRepository.findByIssuedTo(user);
    }
}

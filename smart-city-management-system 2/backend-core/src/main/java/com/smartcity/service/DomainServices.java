package com.smartcity.service;

import com.smartcity.domain.*;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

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

@Service
class WasteService {

    private final WasteBinRepository wasteBinRepository;
    private final NotificationService notificationService;
    private final AuditService auditService;

    public WasteService(WasteBinRepository wasteBinRepository, NotificationService notificationService, AuditService auditService) {
        this.wasteBinRepository = wasteBinRepository;
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    public List<WasteBin> getAllBins() {
        return wasteBinRepository.findAll();
    }

    @Transactional
    public WasteBin updateBinFillLevel(Long binId, Integer fillLevel) {
        WasteBin bin = wasteBinRepository.findById(binId)
                .orElseThrow(() -> new IllegalArgumentException("Waste bin not found"));

        bin.setFillLevel(fillLevel);
        if (fillLevel >= 90) {
            bin.setStatus("CRITICAL");
            notificationService.sendSmsAlert("+15550009999", "CRITICAL ALERT: Bin " + bin.getBinCode() + " at " + bin.getLocation() + " is " + fillLevel + "% full!");
        } else if (fillLevel >= 70) {
            bin.setStatus("NEAR_FULL");
        } else {
            bin.setStatus("OK");
        }

        WasteBin updated = wasteBinRepository.save(bin);

        auditService.log(
                "SYSTEM_TELEMETRY",
                "SYSTEM",
                "WASTE_BIN_TELEMETRY",
                "WasteBin",
                bin.getId().toString(),
                "Bin " + bin.getBinCode() + " fill level updated to " + fillLevel + "% (" + bin.getStatus() + ")",
                "127.0.0.1"
        );

        return updated;
    }
}

@Service
class TrafficService {

    private final TrafficIntersectionRepository trafficRepository;
    private final AuditService auditService;

    public TrafficService(TrafficIntersectionRepository trafficRepository, AuditService auditService) {
        this.trafficRepository = trafficRepository;
        this.auditService = auditService;
    }

    public List<TrafficIntersection> getAllIntersections() {
        return trafficRepository.findAll();
    }

    @Transactional
    public TrafficIntersection updateSignal(Long id, String signalStatus, String congestionLevel) {
        TrafficIntersection intersection = trafficRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Intersection not found"));

        if (signalStatus != null) intersection.setSignalStatus(signalStatus);
        if (congestionLevel != null) intersection.setCongestionLevel(congestionLevel);

        TrafficIntersection updated = trafficRepository.save(intersection);

        auditService.log(
                "TRAFFIC_CONTROLLER",
                "ROLE_DEPT_MANAGER",
                "TRAFFIC_SIGNAL_CHANGE",
                "TrafficIntersection",
                intersection.getId().toString(),
                "Updated signal status to " + signalStatus + " & congestion to " + congestionLevel,
                "127.0.0.1"
        );

        return updated;
    }
}

@Service
class EmergencyService {

    private final EmergencySosRepository emergencyRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final AuditService auditService;

    public EmergencyService(EmergencySosRepository emergencyRepository, UserRepository userRepository,
                            NotificationService notificationService, AuditService auditService) {
        this.emergencyRepository = emergencyRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    public List<EmergencySos> getAllEmergencyAlerts() {
        return emergencyRepository.findAll();
    }

    @Transactional
    public EmergencySos triggerSos(DomainDTOs.TriggerSosRequest request, String username) {
        User user = userRepository.findByUsername(username).orElse(null);

        String code = "SOS-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        EmergencySos sos = new EmergencySos();
        sos.setSosCode(code);
        sos.setType(request.getType());
        sos.setDescription(request.getDescription());
        sos.setLatitude(request.getLatitude());
        sos.setLongitude(request.getLongitude());
        sos.setLocationAddress(request.getLocationAddress());
        sos.setStatus(EmergencySos.Status.TRIGGERED);
        sos.setReportedBy(user);
        sos.setResponderUnit("Unit Dispatching...");

        EmergencySos saved = emergencyRepository.save(sos);

        notificationService.broadcastEmergencyAlert(
                request.getLocationAddress() != null ? request.getLocationAddress() : "City Center Zone",
                "EMERGENCY SOS: " + request.getType() + " reported! Code: " + code
        );

        auditService.log(
                username != null ? username : "CITIZEN",
                "ROLE_CITIZEN",
                "EMERGENCY_SOS_TRIGGER",
                "EmergencySos",
                saved.getId().toString(),
                "Triggered " + request.getType() + " emergency alert code: " + code,
                "127.0.0.1"
        );

        return saved;
    }

    @Transactional
    public EmergencySos dispatchResponder(Long sosId, String responderUnit, EmergencySos.Status status) {
        EmergencySos sos = emergencyRepository.findById(sosId)
                .orElseThrow(() -> new IllegalArgumentException("Emergency alert not found"));

        if (responderUnit != null) sos.setResponderUnit(responderUnit);
        if (status != null) sos.setStatus(status);

        EmergencySos updated = emergencyRepository.save(sos);

        auditService.log(
                "DISPATCH_CENTER",
                "ROLE_DEPT_MANAGER",
                "EMERGENCY_DISPATCH",
                "EmergencySos",
                sos.getId().toString(),
                "Dispatched responder unit " + responderUnit + " to alert " + sos.getSosCode(),
                "127.0.0.1"
        );

        return updated;
    }
}

@Service
class StreetLightService {

    private final StreetLightGridRepository lightRepository;
    private final AuditService auditService;

    public StreetLightService(StreetLightGridRepository lightRepository, AuditService auditService) {
        this.lightRepository = lightRepository;
        this.auditService = auditService;
    }

    public List<StreetLightGrid> getAllGrids() {
        return lightRepository.findAll();
    }

    @Transactional
    public StreetLightGrid toggleGridStatus(Long id, String status) {
        StreetLightGrid grid = lightRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Street light grid not found"));

        grid.setOperationalStatus(status);
        if ("ON".equalsIgnoreCase(status)) {
            grid.setActiveLights(grid.getTotalLights());
        } else if ("OFF".equalsIgnoreCase(status)) {
            grid.setActiveLights(0);
        }
        StreetLightGrid updated = lightRepository.save(grid);

        auditService.log(
                "LIGHTING_OPERATOR",
                "ROLE_DEPT_MANAGER",
                "LIGHTING_GRID_TOGGLE",
                "StreetLightGrid",
                grid.getId().toString(),
                "Toggled grid " + grid.getZoneName() + " operational status to " + status,
                "127.0.0.1"
        );

        return updated;
    }
}

@Service
class AnalyticsService {

    private final ComplaintRepository complaintRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final WasteBinRepository wasteBinRepository;
    private final EmergencySosRepository emergencyRepository;
    private final StreetLightGridRepository lightRepository;

    public AnalyticsService(ComplaintRepository complaintRepository, ParkingLotRepository parkingLotRepository,
                            WasteBinRepository wasteBinRepository, EmergencySosRepository emergencyRepository,
                            StreetLightGridRepository lightRepository) {
        this.complaintRepository = complaintRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.wasteBinRepository = wasteBinRepository;
        this.emergencyRepository = emergencyRepository;
        this.lightRepository = lightRepository;
    }

    public DomainDTOs.AnalyticsSummary getSummary() {
        long totalComplaints = complaintRepository.count();
        long openComplaints = complaintRepository.countByStatus(Complaint.Status.SUBMITTED) + complaintRepository.countByStatus(Complaint.Status.ASSIGNED) + complaintRepository.countByStatus(Complaint.Status.IN_PROGRESS);
        long resolvedComplaints = complaintRepository.countByStatus(Complaint.Status.RESOLVED) + complaintRepository.countByStatus(Complaint.Status.VERIFIED);

        List<ParkingLot> lots = parkingLotRepository.findAll();
        int totalSpots = lots.stream().mapToInt(ParkingLot::getTotalSpots).sum();
        int availSpots = lots.stream().mapToInt(ParkingLot::getAvailableSpots).sum();

        long totalWasteBins = wasteBinRepository.count();
        long criticalWasteBins = wasteBinRepository.findByStatus("CRITICAL").size();

        long activeEmergencyAlerts = emergencyRepository.countByStatus(EmergencySos.Status.TRIGGERED) + emergencyRepository.countByStatus(EmergencySos.Status.DISPATCHED);
        long totalGrids = lightRepository.count();

        return new DomainDTOs.AnalyticsSummary(
                totalComplaints, openComplaints, resolvedComplaints,
                lots.size(), totalSpots, availSpots,
                totalWasteBins, criticalWasteBins, activeEmergencyAlerts, totalGrids
        );
    }
}

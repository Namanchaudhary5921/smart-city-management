package com.smartcity.service;

import com.smartcity.domain.Complaint;
import com.smartcity.domain.EmergencySos;
import com.smartcity.domain.ParkingLot;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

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

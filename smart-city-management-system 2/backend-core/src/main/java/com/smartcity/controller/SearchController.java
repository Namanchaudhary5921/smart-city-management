package com.smartcity.controller;

import com.smartcity.domain.Complaint;
import com.smartcity.domain.EmergencySos;
import com.smartcity.domain.ParkingLot;
import com.smartcity.domain.WasteBin;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.repository.ComplaintRepository;
import com.smartcity.repository.EmergencySosRepository;
import com.smartcity.repository.ParkingLotRepository;
import com.smartcity.repository.WasteBinRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
@Tag(name = "Global Search", description = "Unified search across all municipal services and records")
public class SearchController {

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

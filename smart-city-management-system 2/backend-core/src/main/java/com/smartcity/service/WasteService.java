package com.smartcity.service;

import com.smartcity.domain.WasteBin;
import com.smartcity.repository.WasteBinRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WasteService {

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

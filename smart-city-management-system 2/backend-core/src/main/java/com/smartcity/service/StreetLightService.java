package com.smartcity.service;

import com.smartcity.domain.StreetLightGrid;
import com.smartcity.repository.StreetLightGridRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StreetLightService {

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

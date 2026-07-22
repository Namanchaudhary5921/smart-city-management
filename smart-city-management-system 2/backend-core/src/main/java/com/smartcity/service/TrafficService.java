package com.smartcity.service;

import com.smartcity.domain.TrafficIntersection;
import com.smartcity.repository.TrafficIntersectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TrafficService {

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

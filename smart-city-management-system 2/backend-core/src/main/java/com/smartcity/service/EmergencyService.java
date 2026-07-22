package com.smartcity.service;

import com.smartcity.domain.EmergencySos;
import com.smartcity.domain.User;
import com.smartcity.dto.DomainDTOs;
import com.smartcity.repository.EmergencySosRepository;
import com.smartcity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class EmergencyService {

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

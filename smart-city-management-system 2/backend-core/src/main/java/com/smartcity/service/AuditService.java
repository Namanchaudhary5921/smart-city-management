package com.smartcity.service;

import com.smartcity.domain.AuditLog;
import com.smartcity.repository.AuditLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Transactional
    public void log(String username, String userRole, String action, String entityName, String entityId, String details, String ipAddress) {
        AuditLog log = new AuditLog(username, userRole, action, entityName, entityId, details, ipAddress);
        auditLogRepository.save(log);
    }

    public List<AuditLog> getRecentLogs() {
        return auditLogRepository.findTop50ByOrderByTimestampDesc();
    }
}

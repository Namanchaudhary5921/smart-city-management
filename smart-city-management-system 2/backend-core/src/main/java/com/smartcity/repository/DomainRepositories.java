package com.smartcity.repository;

import com.smartcity.domain.WasteBin;
import com.smartcity.domain.TrafficIntersection;
import com.smartcity.domain.EmergencySos;
import com.smartcity.domain.StreetLightGrid;
import com.smartcity.domain.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WasteBinRepository extends JpaRepository<WasteBin, Long> {
    Optional<WasteBin> findByBinCode(String binCode);
    List<WasteBin> findByStatus(String status);
    List<WasteBin> findByFillLevelGreaterThanEqual(Integer minFillLevel);
}

@Repository
interface TrafficIntersectionRepository extends JpaRepository<TrafficIntersection, Long> {
    List<TrafficIntersection> findByCongestionLevel(String congestionLevel);
}

@Repository
interface EmergencySosRepository extends JpaRepository<EmergencySos, Long> {
    Optional<EmergencySos> findBySosCode(String sosCode);
    List<EmergencySos> findByStatus(EmergencySos.Status status);
    long countByStatus(EmergencySos.Status status);
}

@Repository
interface StreetLightGridRepository extends JpaRepository<StreetLightGrid, Long> {
    Optional<StreetLightGrid> findByGridCode(String gridCode);
    List<StreetLightGrid> findByOperationalStatus(String operationalStatus);
}

@Repository
interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findTop50ByOrderByTimestampDesc();
    List<AuditLog> findByUsername(String username);
}

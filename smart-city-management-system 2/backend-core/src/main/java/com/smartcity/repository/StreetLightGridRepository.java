package com.smartcity.repository;

import com.smartcity.domain.StreetLightGrid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StreetLightGridRepository extends JpaRepository<StreetLightGrid, Long> {
    Optional<StreetLightGrid> findByGridCode(String gridCode);
    List<StreetLightGrid> findByOperationalStatus(String operationalStatus);
}

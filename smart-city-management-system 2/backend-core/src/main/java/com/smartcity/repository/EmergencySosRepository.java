package com.smartcity.repository;

import com.smartcity.domain.EmergencySos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmergencySosRepository extends JpaRepository<EmergencySos, Long> {
    Optional<EmergencySos> findBySosCode(String sosCode);
    List<EmergencySos> findByStatus(EmergencySos.Status status);
    long countByStatus(EmergencySos.Status status);
}

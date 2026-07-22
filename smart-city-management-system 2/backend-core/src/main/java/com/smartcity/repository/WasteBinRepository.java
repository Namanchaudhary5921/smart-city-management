package com.smartcity.repository;

import com.smartcity.domain.WasteBin;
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

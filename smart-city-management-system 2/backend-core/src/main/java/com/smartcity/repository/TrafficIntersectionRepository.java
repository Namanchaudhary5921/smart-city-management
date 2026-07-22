package com.smartcity.repository;

import com.smartcity.domain.TrafficIntersection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrafficIntersectionRepository extends JpaRepository<TrafficIntersection, Long> {
    List<TrafficIntersection> findByCongestionLevel(String congestionLevel);
}

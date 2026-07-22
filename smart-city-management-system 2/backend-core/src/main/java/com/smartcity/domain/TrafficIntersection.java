package com.smartcity.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "traffic_intersections")
public class TrafficIntersection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String intersectionName;

    @Column(nullable = false)
    private String location;

    private String signalStatus; // RED, YELLOW, GREEN

    private String congestionLevel; // LOW, MODERATE, HIGH, SEVERE

    private Integer activeIncidentsCount;

    private LocalDateTime updatedAt;

    public TrafficIntersection() {}

    public TrafficIntersection(Long id, String intersectionName, String location, String signalStatus, String congestionLevel, Integer activeIncidentsCount) {
        this.id = id;
        this.intersectionName = intersectionName;
        this.location = location;
        this.signalStatus = signalStatus;
        this.congestionLevel = congestionLevel;
        this.activeIncidentsCount = activeIncidentsCount;
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIntersectionName() { return intersectionName; }
    public void setIntersectionName(String intersectionName) { this.intersectionName = intersectionName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSignalStatus() { return signalStatus; }
    public void setSignalStatus(String signalStatus) { this.signalStatus = signalStatus; }

    public String getCongestionLevel() { return congestionLevel; }
    public void setCongestionLevel(String congestionLevel) { this.congestionLevel = congestionLevel; }

    public Integer getActiveIncidentsCount() { return activeIncidentsCount; }
    public void setActiveIncidentsCount(Integer activeIncidentsCount) { this.activeIncidentsCount = activeIncidentsCount; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

package com.smartcity.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "waste_bins")
public class WasteBin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String binCode;

    @Column(nullable = false)
    private String location;

    private Integer fillLevel; // 0-100 percentage

    private String status; // OK, NEAR_FULL, CRITICAL

    private Integer capacityLiters;

    private LocalDateTime lastEmptied;

    private Double latitude;
    private Double longitude;

    public WasteBin() {}

    public WasteBin(Long id, String binCode, String location, Integer fillLevel, String status, Integer capacityLiters, Double latitude, Double longitude) {
        this.id = id;
        this.binCode = binCode;
        this.location = location;
        this.fillLevel = fillLevel;
        this.status = status;
        this.capacityLiters = capacityLiters;
        this.lastEmptied = LocalDateTime.now().minusHours(4);
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBinCode() { return binCode; }
    public void setBinCode(String binCode) { this.binCode = binCode; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Integer getFillLevel() { return fillLevel; }
    public void setFillLevel(Integer fillLevel) { this.fillLevel = fillLevel; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getCapacityLiters() { return capacityLiters; }
    public void setCapacityLiters(Integer capacityLiters) { this.capacityLiters = capacityLiters; }

    public LocalDateTime getLastEmptied() { return lastEmptied; }
    public void setLastEmptied(LocalDateTime lastEmptied) { this.lastEmptied = lastEmptied; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
}

package com.smartcity.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "street_light_grids")
public class StreetLightGrid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String gridCode;

    @Column(nullable = false)
    private String zoneName;

    private Integer totalLights;
    private Integer activeLights;

    private String operationalStatus; // ON, OFF, AUTOMATIC, FAULT

    private Double energyConsumptionKwh;

    private LocalDateTime updatedAt;

    public StreetLightGrid() {}

    public StreetLightGrid(Long id, String gridCode, String zoneName, Integer totalLights, Integer activeLights, String operationalStatus, Double energyConsumptionKwh) {
        this.id = id;
        this.gridCode = gridCode;
        this.zoneName = zoneName;
        this.totalLights = totalLights;
        this.activeLights = activeLights;
        this.operationalStatus = operationalStatus;
        this.energyConsumptionKwh = energyConsumptionKwh;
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

    public String getGridCode() { return gridCode; }
    public void setGridCode(String gridCode) { this.gridCode = gridCode; }

    public String getZoneName() { return zoneName; }
    public void setZoneName(String zoneName) { this.zoneName = zoneName; }

    public Integer getTotalLights() { return totalLights; }
    public void setTotalLights(Integer totalLights) { this.totalLights = totalLights; }

    public Integer getActiveLights() { return activeLights; }
    public void setActiveLights(Integer activeLights) { this.activeLights = activeLights; }

    public String getOperationalStatus() { return operationalStatus; }
    public void setOperationalStatus(String operationalStatus) { this.operationalStatus = operationalStatus; }

    public Double getEnergyConsumptionKwh() { return energyConsumptionKwh; }
    public void setEnergyConsumptionKwh(Double energyConsumptionKwh) { this.energyConsumptionKwh = energyConsumptionKwh; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

package com.smartcity.dto;

import com.smartcity.domain.EmergencySos;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class DomainDTOs {

    public static class ReserveParkingRequest {
        @NotNull
        private Long parkingLotId;
        @NotBlank
        private String vehicleNumber;
        private Integer durationHours;

        public Long getParkingLotId() { return parkingLotId; }
        public void setParkingLotId(Long parkingLotId) { this.parkingLotId = parkingLotId; }

        public String getVehicleNumber() { return vehicleNumber; }
        public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

        public Integer getDurationHours() { return durationHours; }
        public void setDurationHours(Integer durationHours) { this.durationHours = durationHours; }
    }

    public static class UpdateWasteBinRequest {
        private Integer fillLevel;
        private String status;

        public Integer getFillLevel() { return fillLevel; }
        public void setFillLevel(Integer fillLevel) { this.fillLevel = fillLevel; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public static class TriggerSosRequest {
        @NotNull
        private EmergencySos.Type type;
        private String description;
        private Double latitude;
        private Double longitude;
        private String locationAddress;

        public EmergencySos.Type getType() { return type; }
        public void setType(EmergencySos.Type type) { this.type = type; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public Double getLatitude() { return latitude; }
        public void setLatitude(Double latitude) { this.latitude = latitude; }

        public Double getLongitude() { return longitude; }
        public void setLongitude(Double longitude) { this.longitude = longitude; }

        public String getLocationAddress() { return locationAddress; }
        public void setLocationAddress(String locationAddress) { this.locationAddress = locationAddress; }
    }

    public static class AnalyticsSummary {
        private long totalComplaints;
        private long openComplaints;
        private long resolvedComplaints;
        private long totalParkingLots;
        private int totalParkingSpots;
        private int availableParkingSpots;
        private long totalWasteBins;
        private long criticalWasteBins;
        private long activeEmergencyAlerts;
        private long totalStreetLightGrids;

        public AnalyticsSummary(long totalComplaints, long openComplaints, long resolvedComplaints,
                                long totalParkingLots, int totalParkingSpots, int availableParkingSpots,
                                long totalWasteBins, long criticalWasteBins, long activeEmergencyAlerts, long totalStreetLightGrids) {
            this.totalComplaints = totalComplaints;
            this.openComplaints = openComplaints;
            this.resolvedComplaints = resolvedComplaints;
            this.totalParkingLots = totalParkingLots;
            this.totalParkingSpots = totalParkingSpots;
            this.availableParkingSpots = availableParkingSpots;
            this.totalWasteBins = totalWasteBins;
            this.criticalWasteBins = criticalWasteBins;
            this.activeEmergencyAlerts = activeEmergencyAlerts;
            this.totalStreetLightGrids = totalStreetLightGrids;
        }

        public long getTotalComplaints() { return totalComplaints; }
        public long getOpenComplaints() { return openComplaints; }
        public long getResolvedComplaints() { return resolvedComplaints; }
        public long getTotalParkingLots() { return totalParkingLots; }
        public int getTotalParkingSpots() { return totalParkingSpots; }
        public int getAvailableParkingSpots() { return availableParkingSpots; }
        public long getTotalWasteBins() { return totalWasteBins; }
        public long getCriticalWasteBins() { return criticalWasteBins; }
        public long getActiveEmergencyAlerts() { return activeEmergencyAlerts; }
        public long getTotalStreetLightGrids() { return totalStreetLightGrids; }
    }

    public static class GlobalSearchResult {
        private String query;
        private List<?> complaints;
        private List<?> parkingLots;
        private List<?> wasteBins;
        private List<?> emergencyAlerts;

        public GlobalSearchResult(String query, List<?> complaints, List<?> parkingLots, List<?> wasteBins, List<?> emergencyAlerts) {
            this.query = query;
            this.complaints = complaints;
            this.parkingLots = parkingLots;
            this.wasteBins = wasteBins;
            this.emergencyAlerts = emergencyAlerts;
        }

        public String getQuery() { return query; }
        public List<?> getComplaints() { return complaints; }
        public List<?> getParkingLots() { return parkingLots; }
        public List<?> getWasteBins() { return wasteBins; }
        public List<?> getEmergencyAlerts() { return emergencyAlerts; }
    }
}

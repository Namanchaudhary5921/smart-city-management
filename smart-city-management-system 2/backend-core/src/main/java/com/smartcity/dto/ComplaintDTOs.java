package com.smartcity.dto;

import com.smartcity.domain.Complaint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ComplaintDTOs {

    public static class CreateComplaintRequest {
        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Description is required")
        private String description;

        @NotBlank(message = "Category is required")
        private String category;

        @NotNull(message = "Severity is required")
        private Complaint.Severity severity;

        private Double latitude;
        private Double longitude;
        private String locationAddress;
        private String department;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }

        public Complaint.Severity getSeverity() { return severity; }
        public void setSeverity(Complaint.Severity severity) { this.severity = severity; }

        public Double getLatitude() { return latitude; }
        public void setLatitude(Double latitude) { this.latitude = latitude; }

        public Double getLongitude() { return longitude; }
        public void setLongitude(Double longitude) { this.longitude = longitude; }

        public String getLocationAddress() { return locationAddress; }
        public void setLocationAddress(String locationAddress) { this.locationAddress = locationAddress; }

        public String getDepartment() { return department; }
        public void setDepartment(String department) { this.department = department; }
    }

    public static class AssignWorkerRequest {
        @NotNull(message = "Worker ID is required")
        private Long workerId;

        public Long getWorkerId() { return workerId; }
        public void setWorkerId(Long workerId) { this.workerId = workerId; }
    }

    public static class UpdateStatusRequest {
        @NotNull(message = "Status is required")
        private Complaint.Status status;
        private String resolutionNotes;

        public Complaint.Status getStatus() { return status; }
        public void setStatus(Complaint.Status status) { this.status = status; }

        public String getResolutionNotes() { return resolutionNotes; }
        public void setResolutionNotes(String resolutionNotes) { this.resolutionNotes = resolutionNotes; }
    }
}

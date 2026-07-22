package com.smartcity.service;

import com.smartcity.domain.Complaint;
import com.smartcity.domain.User;
import com.smartcity.dto.ComplaintDTOs;
import com.smartcity.repository.ComplaintRepository;
import com.smartcity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final AuditService auditService;

    public ComplaintService(ComplaintRepository complaintRepository, UserRepository userRepository,
                            NotificationService notificationService, AuditService auditService) {
        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
        this.auditService = auditService;
    }

    @Transactional
    public Complaint createComplaint(ComplaintDTOs.CreateComplaintRequest request, String username) {
        User citizen = userRepository.findByUsername(username)
                .orElse(null);

        Complaint complaint = new Complaint();
        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCategory(request.getCategory());
        complaint.setSeverity(request.getSeverity());
        complaint.setLatitude(request.getLatitude());
        complaint.setLongitude(request.getLongitude());
        complaint.setLocationAddress(request.getLocationAddress());
        complaint.setStatus(Complaint.Status.SUBMITTED);
        complaint.setSubmittedBy(citizen);
        
        // Auto-assign department based on category
        String department = request.getDepartment();
        if (department == null || department.isBlank()) {
            department = determineDepartment(request.getCategory());
        }
        complaint.setDepartment(department);

        Complaint saved = complaintRepository.save(complaint);

        if (citizen != null && citizen.getEmail() != null) {
            notificationService.sendEmailNotification(
                    citizen.getEmail(),
                    "Complaint Submitted: Ticket #" + saved.getId(),
                    "Your complaint '" + saved.getTitle() + "' has been logged and assigned to department: " + saved.getDepartment()
            );
        }

        auditService.log(
                username != null ? username : "CITIZEN",
                "ROLE_CITIZEN",
                "COMPLAINT_CREATE",
                "Complaint",
                saved.getId().toString(),
                "Created complaint: " + saved.getTitle() + " under department: " + saved.getDepartment(),
                "127.0.0.1"
        );

        return saved;
    }

    @Transactional
    public Complaint assignWorker(Long complaintId, Long workerId, String managerUsername) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new IllegalArgumentException("Complaint not found with ID: " + complaintId));

        User worker = userRepository.findById(workerId)
                .orElseThrow(() -> new IllegalArgumentException("Worker not found with ID: " + workerId));

        complaint.setAssignedTo(worker);
        complaint.setStatus(Complaint.Status.ASSIGNED);
        Complaint updated = complaintRepository.save(complaint);

        notificationService.sendSmsAlert(
                worker.getPhoneNumber() != null ? worker.getPhoneNumber() : "+15551234567",
                "New Task Assigned: Complaint #" + updated.getId() + " - " + updated.getTitle()
        );

        auditService.log(
                managerUsername,
                "ROLE_DEPT_MANAGER",
                "COMPLAINT_ASSIGN_WORKER",
                "Complaint",
                updated.getId().toString(),
                "Assigned worker " + worker.getUsername() + " to complaint #" + updated.getId(),
                "127.0.0.1"
        );

        return updated;
    }

    @Transactional
    public Complaint updateStatus(Long complaintId, ComplaintDTOs.UpdateStatusRequest request, String actorUsername) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new IllegalArgumentException("Complaint not found with ID: " + complaintId));

        complaint.setStatus(request.getStatus());
        if (request.getResolutionNotes() != null) {
            complaint.setResolutionNotes(request.getResolutionNotes());
        }
        Complaint updated = complaintRepository.save(complaint);

        if (updated.getSubmittedBy() != null && updated.getSubmittedBy().getEmail() != null) {
            notificationService.sendEmailNotification(
                    updated.getSubmittedBy().getEmail(),
                    "Status Update: Ticket #" + updated.getId(),
                    "Your complaint '" + updated.getTitle() + "' status has been updated to: " + updated.getStatus()
            );
        }

        auditService.log(
                actorUsername,
                "SYSTEM",
                "COMPLAINT_UPDATE_STATUS",
                "Complaint",
                updated.getId().toString(),
                "Updated status to " + updated.getStatus() + " for complaint #" + updated.getId(),
                "127.0.0.1"
        );

        return updated;
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public List<Complaint> getComplaintsBySubmittedUser(String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return List.of();
        return complaintRepository.findBySubmittedBy(user);
    }

    public List<Complaint> getComplaintsByAssignedWorker(String workerUsername) {
        User worker = userRepository.findByUsername(workerUsername).orElse(null);
        if (worker == null) return List.of();
        return complaintRepository.findByAssignedTo(worker);
    }

    private String determineDepartment(String category) {
        if (category == null) return "Public Works";
        return switch (category.toLowerCase()) {
            case "sanitation", "waste", "garbage" -> "Sanitation Dept";
            case "roads", "pothole", "traffic" -> "Transportation Dept";
            case "water", "drainage", "sewage" -> "Water Utilities";
            case "electricity", "streetlights", "power" -> "Electrical Grid Dept";
            default -> "City Services";
        };
    }
}

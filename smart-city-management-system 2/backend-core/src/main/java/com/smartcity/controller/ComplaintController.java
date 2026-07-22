package com.smartcity.controller;

import com.smartcity.domain.Complaint;
import com.smartcity.dto.ComplaintDTOs;
import com.smartcity.service.ComplaintService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/complaints")
@Tag(name = "Complaint Management", description = "Endpoints for creating complaints, assigning workers, and status updates")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping
    @Operation(summary = "Get all municipal complaints")
    public ResponseEntity<List<Complaint>> getAllComplaints() {
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @PostMapping
    @Operation(summary = "Submit a new citizen complaint")
    public ResponseEntity<Complaint> createComplaint(@Valid @RequestBody ComplaintDTOs.CreateComplaintRequest request, Principal principal) {
        String username = principal != null ? principal.getName() : "citizen_alice";
        Complaint complaint = complaintService.createComplaint(request, username);
        return ResponseEntity.ok(complaint);
    }

    @PutMapping("/{id}/assign")
    @Operation(summary = "Assign a field worker to a complaint")
    public ResponseEntity<Complaint> assignWorker(@PathVariable Long id, @Valid @RequestBody ComplaintDTOs.AssignWorkerRequest request, Principal principal) {
        String managerUsername = principal != null ? principal.getName() : "manager_sanitation";
        Complaint updated = complaintService.assignWorker(id, request.getWorkerId(), managerUsername);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update complaint status (IN_PROGRESS, RESOLVED, VERIFIED)")
    public ResponseEntity<Complaint> updateStatus(@PathVariable Long id, @Valid @RequestBody ComplaintDTOs.UpdateStatusRequest request, Principal principal) {
        String actorUsername = principal != null ? principal.getName() : "worker_dave";
        Complaint updated = complaintService.updateStatus(id, request, actorUsername);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/my")
    @Operation(summary = "Get complaints submitted by or assigned to current user")
    public ResponseEntity<List<Complaint>> getMyComplaints(Principal principal) {
        String username = principal != null ? principal.getName() : "citizen_alice";
        List<Complaint> submitted = complaintService.getComplaintsBySubmittedUser(username);
        if (submitted.isEmpty()) {
            submitted = complaintService.getComplaintsByAssignedWorker(username);
        }
        return ResponseEntity.ok(submitted);
    }
}

package com.smartcity.repository;

import com.smartcity.domain.Complaint;
import com.smartcity.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findBySubmittedBy(User submittedBy);
    List<Complaint> findByAssignedTo(User assignedTo);
    List<Complaint> findByDepartment(String department);
    List<Complaint> findByStatus(Complaint.Status status);
    List<Complaint> findByCategoryContainingIgnoreCaseOrTitleContainingIgnoreCase(String category, String title);
    long countByStatus(Complaint.Status status);
}

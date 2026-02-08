package com.example.ApproveX.Repository;

import com.example.ApproveX.entity.Enums;
import com.example.ApproveX.entity.LeaveRequest;
import com.example.ApproveX.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {

    // Get all leaves of a specific employee
    List<LeaveRequest> findByEmployee(User employee);

    // Get all leaves with a specific status
    List<LeaveRequest> findByStatus(Enums.LeaveStatus status);

    // Leaves of employees under this manager
    List<LeaveRequest> findByEmployee_Manager(User manager);

    List<LeaveRequest> findByEmployee_Manager_IdAndStatus(
            Long managerId,
            Enums.LeaveStatus status
    );

}

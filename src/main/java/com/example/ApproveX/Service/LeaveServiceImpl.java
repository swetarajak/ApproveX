package com.example.ApproveX.Service;

import com.example.ApproveX.Repository.LeaveRepository;
import com.example.ApproveX.Repository.UserRespository;
import com.example.ApproveX.dto.ApplyLeaveRequestDTO;
import com.example.ApproveX.dto.LeaveResponseDTO;
import com.example.ApproveX.entity.Enums;
import com.example.ApproveX.entity.LeaveRequest;
import com.example.ApproveX.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepo;
    private final UserRespository userRepo;

    public LeaveServiceImpl(LeaveRepository leaveRepo, UserRespository userRepo){
        this.leaveRepo = leaveRepo;
        this.userRepo = userRepo;
    }

    @Override
    public LeaveResponseDTO applyLeave(Long userId, ApplyLeaveRequestDTO request) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (request.endDate().isBefore(request.startDate())) {
            throw new RuntimeException("Invalid Leave Date Range");
        }

        int days = (int) ChronoUnit.DAYS.between(request.startDate(), request.endDate()) + 1;

        if(user.getLeaveBalance() < days) {
            throw new RuntimeException("Insufficient leave balance");
        }

        LeaveRequest leave = new LeaveRequest();
        leave.setStartDate(request.startDate());
        leave.setEndDate(request.endDate());
        leave.setReason(request.reason());
        leave.setStatus(Enums.LeaveStatus.PENDING);
        leave.setEmployee(user);

        LeaveRequest saved = leaveRepo.save(leave);

        return mapToDTO(saved);
    }

    @Override
    public LeaveResponseDTO approveLeave(Long leaveId, Long managerId) {
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        User employee = leave.getEmployee();
        int days = (int) ChronoUnit.DAYS.between(leave.getStartDate(), leave.getEndDate()) + 1;

        if(employee.getLeaveBalance() < days) {
            throw new RuntimeException("Insufficient leave balance");
        }
        if (!leave.getEmployee().getManager().getId().equals(managerId)) {
            throw new RuntimeException("You are not authorized to approve this leave");
        }

        employee.setLeaveBalance(employee.getLeaveBalance() - days);
        leave.setStatus(Enums.LeaveStatus.APPROVED);

        LeaveRequest saved = leaveRepo.save(leave);
        return mapToDTO(saved);
    }

    @Override
    public LeaveResponseDTO rejectLeave(Long leaveId, Long managerId) {
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        leave.setStatus(Enums.LeaveStatus.REJECTED);
        return mapToDTO(leaveRepo.save(leave));
    }

    @Override
    public LeaveResponseDTO cancelLeave(Long leaveId, Long userId) {
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        if(!leave.getEmployee().getId().equals(userId)) {
            throw new RuntimeException("User cannot cancel another user's leave");
        }
        // Refund leave days
        int days = (int) ChronoUnit.DAYS.between(leave.getStartDate(), leave.getEndDate()) + 1;
        leave.getEmployee().setLeaveBalance(leave.getEmployee().getLeaveBalance() + days);

        leave.setStatus(Enums.LeaveStatus.CANCELLED);
        return mapToDTO(leaveRepo.save(leave));
    }

    @Override
    public LeaveResponseDTO getLeaveById(Long leaveId) {
        LeaveRequest leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        return mapToDTO(leave);
    }

    @Override
    public List<LeaveResponseDTO> getAllLeaves() {
        return leaveRepo.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveResponseDTO> getLeavesByUser(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return leaveRepo.findByEmployee(user).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveResponseDTO> getPendingLeaves() {
        return leaveRepo.findByStatus(Enums.LeaveStatus.PENDING).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private LeaveResponseDTO mapToDTO(LeaveRequest leave) {

        return new LeaveResponseDTO(
                leave.getId(),
                leave.getEmployee().getId(),
                leave.getEmployee().getName(),
                leave.getEmployee().getManager()!= null?leave.getEmployee().getManager().getId() : null,
                leave.getEmployee().getManager() != null ? leave.getEmployee().getManager().getName() : null,
                leave.getStartDate(),
                leave.getEndDate(),
                leave.getReason(),
                leave.getStatus()
        );
    }
}

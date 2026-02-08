package com.example.ApproveX.dto;

import com.example.ApproveX.entity.Enums;

import java.time.LocalDate;

public record LeaveResponseDTO(
        Long leaveId,
        Long employeeId,
        String employeeName,
        Long managerId,
        String managerName,
        LocalDate startDate,
        LocalDate endDate,
        String reason,
        Enums.LeaveStatus status
) {
}

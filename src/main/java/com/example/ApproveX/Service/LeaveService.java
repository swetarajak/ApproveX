package com.example.ApproveX.Service;

import com.example.ApproveX.dto.ApplyLeaveRequestDTO;
import com.example.ApproveX.dto.LeaveResponseDTO;
import com.example.ApproveX.entity.LeaveRequest;

import java.util.List;

public interface LeaveService {

    // 1️⃣ Apply leave
    LeaveResponseDTO applyLeave(Long userId, ApplyLeaveRequestDTO request);

    // 2️⃣ Approve leave
    LeaveResponseDTO approveLeave(Long leaveId, Long managerId);

    // 3️⃣ Reject leave
    LeaveResponseDTO rejectLeave(Long leaveId, Long managerId);

    // 4️⃣ Cancel leave
    LeaveResponseDTO cancelLeave(Long leaveId, Long userId);


    // 5️⃣ Get leave by ID
    LeaveResponseDTO getLeaveById(Long leaveId);

    // 6️⃣ Get all leaves
    List<LeaveResponseDTO> getAllLeaves();

    // 7️⃣ Get leaves by user
    List<LeaveResponseDTO> getLeavesByUser(Long userId);

    // 8️⃣ Get pending leaves (for manager)
    List<LeaveResponseDTO> getPendingLeaves();


}

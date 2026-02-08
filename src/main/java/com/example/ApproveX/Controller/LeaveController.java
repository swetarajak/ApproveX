package com.example.ApproveX.Controller;

import com.example.ApproveX.Service.LeaveService;
import com.example.ApproveX.dto.ApplyLeaveRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService){
        this.leaveService = leaveService;
    }

    @PostMapping("/apply/{userId}")
    public ResponseEntity<?> applyLeave(
            @PathVariable Long userId,
            @RequestBody @Valid ApplyLeaveRequestDTO request){
        return ResponseEntity.ok(leaveService.applyLeave(userId, request));
    }

    @PutMapping("/approve/{leaveId}/{managerId}")
    public ResponseEntity<?> approveLeave(
            @PathVariable Long leaveId,
            @PathVariable Long managerId) {
        return ResponseEntity.ok(leaveService.approveLeave(leaveId, managerId));
    }

    @PutMapping("/reject/{leaveId}/{managerId}")
    public ResponseEntity<?> rejectLeave(
            @PathVariable Long leaveId,
            @PathVariable Long managerId) {
        return ResponseEntity.ok(leaveService.rejectLeave(leaveId, managerId));
    }

    @PutMapping("/cancel/{leaveId}/{userId}")
    public ResponseEntity<?> cancelLeave(
            @PathVariable Long leaveId,
            @PathVariable Long userId) {
        return ResponseEntity.ok(leaveService.cancelLeave(leaveId, userId));
    }

    @GetMapping("/{leaveId}")
    public ResponseEntity<?> getLeaveById(@PathVariable Long leaveId) {
        return ResponseEntity.ok(leaveService.getLeaveById(leaveId));
    }

    @GetMapping
    public ResponseEntity<?> getAllLeaves() {
        return ResponseEntity.ok(leaveService.getAllLeaves());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getLeavesByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(leaveService.getLeavesByUser(userId));
    }

    @GetMapping("/pending")
    public ResponseEntity<?> getPendingLeaves() {
        return ResponseEntity.ok(leaveService.getPendingLeaves());
    }
}

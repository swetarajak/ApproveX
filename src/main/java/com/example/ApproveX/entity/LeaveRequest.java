package com.example.ApproveX.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private Enums.LeaveStatus status;

    private String reason;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private User employee;

    // ----------- Constructors -----------

    public LeaveRequest() {
    }

    public LeaveRequest(Long id, LocalDate startDate, LocalDate endDate,
                        Enums.LeaveStatus status, String reason, User employee) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.reason = reason;
        this.employee = employee;
    }

    // ----------- Getters & Setters -----------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Enums.LeaveStatus getStatus() {
        return status;
    }

    public void setStatus(Enums.LeaveStatus status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public User getEmployee() {
        return employee;
    }

    public void setEmployee(User employee) {
        this.employee = employee;
    }
}

package com.example.ApproveX.dto;


import com.example.ApproveX.entity.Enums;

public record UserResponseDTO(   Long id,
                                 String name,
                                 String email,
                                 int leaveBalance,
                                 Enums.Role role,
                                 Long managerId) {}

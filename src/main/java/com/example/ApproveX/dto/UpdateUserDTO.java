package com.example.ApproveX.dto;

import com.example.ApproveX.entity.Enums;

public record UpdateUserDTO(
        String name,
        String email,
        Enums.Role role,
        Long managerId
) {}

package com.example.ApproveX.dto;

import com.example.ApproveX.entity.Enums;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserDTO(  @NotBlank String name,
                              @NotBlank String email,
                              @NotBlank String password,
                              @NotNull Enums.Role role,
                              Long managerId // optional, only for employees
){}

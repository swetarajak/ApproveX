package com.example.ApproveX.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ApplyLeaveRequestDTO(
        @NotNull @FutureOrPresent LocalDate startDate,
        @NotNull @Future LocalDate endDate,

        @NotBlank String reason
) {}

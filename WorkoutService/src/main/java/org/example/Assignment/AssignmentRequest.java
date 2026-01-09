package org.example.Assignment;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AssignmentRequest(
        @NotNull Integer userId,
        @NotNull Long workoutId,
        @NotNull LocalDate date
) {}

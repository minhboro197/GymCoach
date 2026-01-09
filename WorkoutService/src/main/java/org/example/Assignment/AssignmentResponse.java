package org.example.Assignment;

import java.time.LocalDate;

public record AssignmentResponse(
        Long assignId,
        Integer userId,
        Long workoutId,
        String workoutName,
        LocalDate date
) {}

package org.example.Assignment;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.example.Workout.WorkoutRequest;

import java.time.LocalDate;

public record AssignmentWithWorkoutRequest (
        @NotNull Integer userId,
        @NotNull @Valid WorkoutRequest workout,
        @NotNull LocalDate date
) {}

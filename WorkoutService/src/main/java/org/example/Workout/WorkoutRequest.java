package org.example.Workout;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.WokoutItems.WorkoutItemRequest;

import java.util.List;

public record WorkoutRequest(
        @NotBlank String name,
        @NotNull String difficulty, // match Enum string
        @NotNull Integer creatorId,
        List<WorkoutItemRequest> items
) {}

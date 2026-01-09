package org.example.WokoutItems;

import jakarta.validation.constraints.NotNull;

public record WorkoutItemRequest(
        @NotNull Long exId,
        @NotNull Integer sets,
        @NotNull Integer reps,
        @NotNull Integer weight
) {}
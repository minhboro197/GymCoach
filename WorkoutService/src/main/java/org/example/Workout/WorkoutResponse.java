package org.example.Workout;

import lombok.Data;
import org.example.WokoutItems.WorkoutItemResponse;

import java.util.List;

public record WorkoutResponse(
        Long workoutId,
        String name,
        String difficulty,
        Integer creatorId,
        List<WorkoutItemResponse> items
) {}

package org.example.Workout;

import org.example.WokoutItems.WorkoutItemResponse;

import java.util.List;

public record WorkoutFullResponse(
        Long workoutId,
        String name,
        String difficulty,
        Integer creatorId,
        List<WorkoutItemResponse> items
) {}

package org.example.Assignment;

import org.example.Workout.Workout;
import org.example.Workout.WorkoutFullResponse;

import java.time.LocalDate;

public record AssignmentFullResponse (
    Long assignId,
    Integer userId,
    WorkoutFullResponse workoutFullResponse,
    String workoutName,
    LocalDate date
){}

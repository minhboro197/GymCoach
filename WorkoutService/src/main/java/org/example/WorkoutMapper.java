package org.example;

import org.example.Assignment.Assignment;
import org.example.Assignment.AssignmentFullResponse;
import org.example.WokoutItems.WorkoutItem;
import org.example.WokoutItems.WorkoutItemResponse;
import org.example.Workout.Workout;
import org.example.Workout.WorkoutFullResponse;
import org.example.Workout.WorkoutResponse;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class WorkoutMapper {
    public WorkoutResponse mapToWorkoutResponse(Workout w) {
        List<WorkoutItemResponse> items = w.getWorkoutItems().stream()
                .map(i -> new WorkoutItemResponse(i.getId(), i.getExId(), i.getSets(), i.getReps(), i.getWeight()))
                .collect(Collectors.toList());

        return new WorkoutResponse(
                w.getWorkoutId(), w.getName(), w.getDifficulty().toString(), w.getCreatorId(), items
        );
    }

    public AssignmentFullResponse toAssignmentResponse(Assignment assignment) {
        if (assignment == null) return null;

        return new AssignmentFullResponse(
                assignment.getAssignId(),
                assignment.getUserId(),
                toWorkoutResponse(assignment.getWorkout()),
                assignment.getWorkout().getName(),
                assignment.getScheduledDate()
        );
    }

    private WorkoutFullResponse toWorkoutResponse(Workout workout) {
        if (workout == null) return null;

        // Convert the list of items
        List<WorkoutItemResponse> itemDtos = (workout.getWorkoutItems() != null)
                ? workout.getWorkoutItems().stream()
                .map(this::toItemResponse)
                .collect(Collectors.toList())
                : Collections.emptyList();

        return new WorkoutFullResponse(
                workout.getWorkoutId(),
                workout.getName(),
                workout.getDifficulty().name(), // or .toString() if you overrode it
                workout.getCreatorId(),
                itemDtos
        );
    }

    private WorkoutItemResponse toItemResponse(WorkoutItem item) {
        if (item == null) return null;

        return new WorkoutItemResponse(
                item.getId(),
                item.getExId(),
                item.getSets(),
                item.getReps(),
                item.getWeight()
        );
    }
}

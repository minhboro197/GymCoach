package org.example.Workout;

import lombok.RequiredArgsConstructor;
import org.example.Assignment.Assignment;
import org.example.Assignment.AssignmentRepository;
import org.example.Assignment.AssignmentRequest;
import org.example.Assignment.AssignmentResponse;
import org.example.WokoutItems.WorkoutItem;
import org.example.WorkoutMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WorkoutService {
    private final AssignmentRepository assignmentRepository;
    private final WorkoutRepository workoutRepository;
    private final WorkoutMapper workoutMapper;
    @Transactional
    public WorkoutResponse createWorkout(WorkoutRequest request) {
        // Build Parent
        Workout workout = Workout.builder()
                .name(request.name())
                .difficulty(DifficultyLevel.valueOf(request.difficulty().toUpperCase()))
                .creatorId(request.creatorId())
                .build();

        // Build Children and maintain relationship
        if (request.items() != null) {
            request.items().forEach(itemDto -> {
                WorkoutItem item = WorkoutItem.builder()
                        .exId(itemDto.exId())
                        .sets(itemDto.sets())
                        .reps(itemDto.reps())
                        .weight(itemDto.weight())
                        .build();
                workout.addWorkoutItem(item);
            });
        }

        Workout saved = workoutRepository.save(workout);
        return workoutMapper.mapToWorkoutResponse(saved);
    }

    @Transactional(readOnly = true)
    public WorkoutResponse getWorkout(Long id) {
        Workout workout = workoutRepository.findWithItemsByWorkoutId(id)
                .orElseThrow(() -> new RuntimeException("Workout not found"));
        return workoutMapper.mapToWorkoutResponse(workout);
    }

}

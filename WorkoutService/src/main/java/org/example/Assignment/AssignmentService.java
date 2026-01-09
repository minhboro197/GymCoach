package org.example.Assignment;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.GRPC.UserClientService;
import org.example.WokoutItems.WorkoutItem;
import org.example.Workout.DifficultyLevel;
import org.example.Workout.Workout;
import org.example.Workout.WorkoutRepository;
import org.example.WorkoutMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentService {
    private final AssignmentRepository assignmentRepository;
    private final WorkoutRepository workoutRepository;
    private final WorkoutMapper workoutMapper;
    private final UserClientService userClientService;

    @Transactional
    public AssignmentResponse assignWorkout(AssignmentRequest request) {
        Workout workout = workoutRepository.findById(request.workoutId())
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        Assignment assignment = Assignment.builder()
                .userId(request.userId())
                .workout(workout)
                .scheduledDate(request.date())
                .build();

        Assignment saved = assignmentRepository.save(assignment);

        return new AssignmentResponse(
                saved.getAssignId(),
                saved.getUserId(),
                saved.getWorkout().getWorkoutId(),
                saved.getWorkout().getName(),
                saved.getScheduledDate()
        );
    }
    @Transactional
    public List<AssignmentResponse> bulkImport(List<AssignmentWithWorkoutRequest> requests) {

        // Collections to hold our entities
        List<Workout> workoutsToSave = new ArrayList<>();
        List<Assignment> assignmentsToSave = new ArrayList<>();

        // 1. Build the Object Graph in Memory
        for (AssignmentWithWorkoutRequest req : requests) {

            // A. Create the Workout (No ID yet)
            Workout workout = Workout.builder()
                    .name(req.workout().name())
                    .difficulty(DifficultyLevel.valueOf(req.workout().difficulty()))
                    .creatorId(req.workout().creatorId())
                    .build();

            // Handle items...
            if (req.workout().items() != null) {
                req.workout().items().forEach(item ->
                        workout.addWorkoutItem(WorkoutItem.builder()
                                .exId(item.exId())
                                .sets(item.sets())
                                .reps(item.reps())
                                .weight(item.weight())
                                .build())
                );
            }

            // B. Create the Assignment AND Link it to the Workout immediately
            Assignment assignment = Assignment.builder()
                    .userId(req.userId())
                    .scheduledDate(req.date())
                    .workout(workout) // Linking the Memory Reference here
                    .build();

            // C. Add to separate lists for batch processing
            workoutsToSave.add(workout);
            assignmentsToSave.add(assignment);
        }

        // Save Workouts
        workoutRepository.saveAll(workoutsToSave);

        // Save Assignments
        List<Assignment> savedAssignments = assignmentRepository.saveAll(assignmentsToSave);

        // Return Responses
        return savedAssignments.stream()
                .map(a -> new AssignmentResponse(
                        a.getAssignId(),
                        a.getUserId(),
                        a.getWorkout().getWorkoutId(), // This will now be populated
                        a.getWorkout().getName(),
                        a.getScheduledDate()
                ))
                .toList();
    }
    @Transactional(readOnly = true)
    public AssignmentFullResponse getAssignmentById(Long id){
        Assignment assignment = assignmentRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("No assign found"));
        return workoutMapper.toAssignmentResponse(assignment);
    }

    public List<AssignmentFullResponse> getBetweenDate(String email, LocalDate startTime, LocalDate endTime){
        Integer id = userClientService.getUserId(email);
        List<Assignment> assignments = assignmentRepository.findByUserIdAndScheduledDateBetween(id, startTime, endTime);
        return assignments.stream()
                .map(workoutMapper::toAssignmentResponse)
                .toList();
    }
}

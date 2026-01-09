package org.example.Workout;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    // FETCH JOIN to load items immediately when requested
    @EntityGraph(attributePaths = {"workoutItems"})
    Optional<Workout> findWithItemsByWorkoutId(Long workoutId);
}

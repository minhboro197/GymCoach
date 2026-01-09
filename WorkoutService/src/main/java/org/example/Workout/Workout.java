package org.example.Workout;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.example.WokoutItems.WorkoutItem;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "workouts")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workoutId;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private DifficultyLevel difficulty;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "creator_id", nullable = false)
    private Integer creatorId;

    // Bidirectional relationship managed efficiently
    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<WorkoutItem> workoutItems = new HashSet<>();

    // Helper method to sync bidirectional state
    public void addWorkoutItem(WorkoutItem item) {
        workoutItems.add(item);
        item.setWorkout(this);
    }
}

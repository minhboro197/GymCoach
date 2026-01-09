package org.example.WokoutItems;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.example.Workout.Workout;

@Entity
@Table(name = "workout_items")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_id", nullable = false)
    private Workout workout;

    @Column(name = "ex_id")
    private Long exId;

    private Integer sets;
    private Integer reps;
    private Integer weight;
}

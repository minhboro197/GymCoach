package org.example.WokoutItems;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutItemRepository extends JpaRepository<WorkoutItem, Long> {
}

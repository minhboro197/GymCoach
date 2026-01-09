package org.example.Assignment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    // Find schedules for a user
    List<Assignment> findByUserIdAndScheduledDateBetween(Integer userId, LocalDate start, LocalDate end);
}

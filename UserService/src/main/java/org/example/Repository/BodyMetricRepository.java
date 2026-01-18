package org.example.Repository;

import org.example.BodyMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BodyMetricRepository extends JpaRepository<BodyMetric, Integer> {

    // Fetch metrics for a specific user ordered by date
    List<BodyMetric> findByUserIdOrderByRecordedAtDesc(Integer userId);

    // Get only the latest entry for a dashboard view
    @Query("SELECT b FROM BodyMetric b WHERE b.user.id = :userId ORDER BY b.recordedAt DESC LIMIT 1")
    Optional<BodyMetric> findLatestByUserId(@Param("userId") Integer userId);

    List<BodyMetric> findByUserIdAndRecordedAtBetween(Integer userId, LocalDate startTime, LocalDate endTime);

    Optional<BodyMetric> findByUserIdAndRecordedAt(Integer userId, LocalDate date);
}

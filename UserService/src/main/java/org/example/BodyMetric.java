package org.example;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "body_metrics")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BodyMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Double weightKg;
    private Double heightCm;
    private Double bodyFatPercentage;
    private Double muscleMassKg;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private Users user;

    // Logic Layer: Automatic BMI calculation
    public Double getBmi() {
        if (heightCm == null || weightKg == null || heightCm == 0) return 0.0;
        double heightInMeters = heightCm / 100;
        return weightKg / (heightInMeters * heightInMeters);
    }
}

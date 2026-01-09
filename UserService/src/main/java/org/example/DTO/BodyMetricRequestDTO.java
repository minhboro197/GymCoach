package org.example.DTO;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BodyMetricRequestDTO {

    @NotNull(message = "Weight is required")
    @DecimalMin(value = "20.0", message = "Weight must be at least 20kg")
    @DecimalMax(value = "500.0", message = "Weight must be realistic")
    private Double weightKg;

    @NotNull(message = "Height is required")
    @DecimalMin(value = "50.0", message = "Height must be at least 50cm")
    @DecimalMax(value = "250.0", message = "Height must be realistic")
    private Double heightCm;

    @DecimalMin(value = "1.0", message = "Body fat cannot be below 1%")
    @DecimalMax(value = "70.0", message = "Body fat must be realistic")
    private Double bodyFatPercentage;

    @DecimalMin(value = "10.0", message = "Muscle mass must be at least 10kg")
    private Double muscleMassKg;

    // Optional: Allow the client to specify a date (e.g., logging a past workout)
    // Defaulting to now() in the service layer if this is null.
    @PastOrPresent(message = "You cannot log metrics for the future")
    private LocalDateTime recordedAt;
}

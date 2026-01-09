package org.example.Service;

import lombok.RequiredArgsConstructor;
import org.example.BodyMetric;
import org.example.DTO.BodyMetricRequestDTO;
import org.example.Repository.BodyMetricRepository;
import org.example.Repository.UserRepository;
import org.example.Users;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BodyMetricService {

    private final BodyMetricRepository metricRepository;
    private final UserRepository userRepository;

    @Transactional
    public BodyMetric logMetric(String email, BodyMetricRequestDTO request) {
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BodyMetric metric = BodyMetric.builder()
                .weightKg(request.getWeightKg())
                .heightCm(request.getHeightCm())
                .bodyFatPercentage(request.getBodyFatPercentage())
                .muscleMassKg(request.getMuscleMassKg())
                .recordedAt(LocalDateTime.now())
                .user(user)
                .build();

        return metricRepository.save(metric);
    }
    public BodyMetric getLatest(String email){
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return metricRepository.findLatestByUserId(user.getId()).orElseThrow(()-> new RuntimeException("No health metric found"));
    }

    public List<BodyMetric> getUserHistory(String email) {
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return metricRepository.findByUserIdOrderByRecordedAtDesc(user.getId());
    }
}

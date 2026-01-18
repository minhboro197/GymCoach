package org.example.Service;

import lombok.RequiredArgsConstructor;
import org.example.BodyMetric;
import org.example.DTO.BodyMetricRequestDTO;
import org.example.Repository.BodyMetricRepository;
import org.example.Repository.UserRepository;
import org.example.Users;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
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

        LocalDate today = LocalDate.now();
        BodyMetric metric = metricRepository.findByUserIdAndRecordedAt(user.getId(), today)
                .orElseGet(() -> BodyMetric.builder()
                        .user(user)
                        .recordedAt(today)
                        .build());

        metric.setWeightKg(request.getWeightKg());
        metric.setHeightCm(request.getHeightCm());
        metric.setBodyFatPercentage(request.getBodyFatPercentage());
        metric.setMuscleMassKg(request.getMuscleMassKg());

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

    public List<BodyMetric> getUserHistoryBetweenDate(String email, LocalDate startTime, LocalDate endTime){
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return metricRepository.findByUserIdAndRecordedAtBetween(user.getId(), startTime,endTime);
    }
}

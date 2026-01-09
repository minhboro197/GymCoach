package org.example.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.BodyMetric;
import org.example.DTO.BodyMetricRequestDTO;
import org.example.Service.BodyMetricService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bodymetrics")
@RequiredArgsConstructor
public class BodyMetricController {

    private final BodyMetricService metricService;

    @PostMapping
    public ResponseEntity<BodyMetric> createMetric(
            @RequestHeader("X-Username") String username,
            @Valid @RequestBody BodyMetricRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(metricService.logMetric(username, request));
    }

    @GetMapping("/lastest")
    public ResponseEntity<BodyMetric> getLastest(@RequestHeader("X-Username") String username){
        return ResponseEntity.ok(metricService.getLatest(username));

    }

    @GetMapping("/history")
    public ResponseEntity<List<BodyMetric>> getHistory(@RequestHeader("X-Username") String username) {
        return ResponseEntity.ok(metricService.getUserHistory(username));
    }
}

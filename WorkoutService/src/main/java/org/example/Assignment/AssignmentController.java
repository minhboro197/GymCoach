package org.example.Assignment;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.example.Workout.WorkoutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping("/testpassdown")
    public ResponseEntity<String> passDownTest(@RequestHeader("X-Username") String username){
        System.out.println(username);
        return ResponseEntity.ok(username);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentFullResponse> getAssignmentById(@PathVariable Long id){
        return new ResponseEntity<>(assignmentService.getAssignmentById(id), HttpStatus.ACCEPTED);
    }

    @GetMapping("/between-date-for-user")
    public ResponseEntity<List<AssignmentFullResponse>> getAssignmentBetween(
            @RequestHeader("X-Username") String username, // email
            @RequestParam LocalDate startTime,
            @RequestParam LocalDate endTime){
        System.out.println(startTime);
        System.out.println(endTime);
        return new ResponseEntity<>(assignmentService.getBetweenDate(username ,startTime,endTime),HttpStatus.ACCEPTED);
    }

    @PostMapping("/assign")
    public ResponseEntity<AssignmentResponse> assignWorkout(@RequestBody AssignmentRequest request) {
        return new ResponseEntity<>(assignmentService.assignWorkout(request), HttpStatus.CREATED);
    }

    @PostMapping("/bulk-assign")
    public ResponseEntity<List<AssignmentResponse>> bulkImport(@RequestBody List<AssignmentWithWorkoutRequest> requests){
        List<AssignmentResponse> responses = assignmentService.bulkImport(requests);
        return new ResponseEntity<>(responses, HttpStatus.CREATED);
    }
}

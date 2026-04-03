package org.Employee.Employee;

import jakarta.validation.Valid;
import org.Employee.Employee.DTO.EmployeeRequestDTO;
import org.Employee.PerformanceReview.PerformanceReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;
    @Autowired
    private PerformanceReviewService reviewService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody EmployeeRequestDTO req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping
    public ResponseEntity<?> filter(
            @RequestParam String department,
            @RequestParam Double minRating) {
        return ResponseEntity.ok(service.filter(department, minRating));
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<?> getReviews(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getEmployeeReviews(id));
    }
}

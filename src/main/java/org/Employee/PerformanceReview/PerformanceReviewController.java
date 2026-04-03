package org.Employee.PerformanceReview;

import jakarta.validation.Valid;
import org.Employee.PerformanceReview.DTO.PerformanceReviewRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviews")
public class PerformanceReviewController {
    @Autowired
    private PerformanceReviewService service;

    @PostMapping
    public ResponseEntity<?> submit(@Valid @RequestBody PerformanceReviewRequestDTO req) {
        return ResponseEntity.ok(service.submit(req));
    }
}

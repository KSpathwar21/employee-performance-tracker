package org.Employee.ReviewCycle;

import jakarta.validation.Valid;
import org.Employee.ReviewCycle.DTO.ReviewCycleRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cycles")
public class ReviewCycleController {

    @Autowired
    private ReviewCycleService service;

    @Autowired
    private CycleSummaryService cycleSummaryService;


    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ReviewCycleRequestDTO req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<?> summary(@PathVariable Long id) {
        return ResponseEntity.ok(cycleSummaryService.getSummary(id));
    }
}

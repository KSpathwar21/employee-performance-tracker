package org.Employee.Goal;

import jakarta.validation.Valid;
import org.Employee.Goal.DTO.GoalRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/goals")
public class GoalController {

    @Autowired
    private GoalService service;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody GoalRequestDTO req) {
        return ResponseEntity.ok(service.create(req));
    }
}

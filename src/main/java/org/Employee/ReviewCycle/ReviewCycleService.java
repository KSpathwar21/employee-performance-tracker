package org.Employee.ReviewCycle;

import org.Employee.Employee.EmployeeService;
import org.Employee.Exception.ResourceNotFoundException;
import org.Employee.Goal.GoalRepository;
import org.Employee.Goal.GoalService;
import org.Employee.PerformanceReview.PerformanceReviewRepository;
import org.Employee.PerformanceReview.PerformanceReviewService;
import org.Employee.ReviewCycle.DTO.ReviewCycleRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReviewCycleService {

        @Autowired
        private ReviewCycleRepository repo;


        public ReviewCycle create(ReviewCycleRequestDTO req) {

            if (req.getStartDate().isAfter(req.getEndDate())) {
                throw new RuntimeException("Start date must be before end date");
            }

            repo.findByName(req.getName())
                    .ifPresent(c -> {
                        throw new RuntimeException("Cycle already exists");
                    });

            ReviewCycle rc = new ReviewCycle();
            rc.setName(req.getName());
            rc.setStartDate(req.getStartDate());
            rc.setEndDate(req.getEndDate());

            return repo.save(rc);
        }

        public ReviewCycle getByIdOrThrow(Long id) {
            return repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Review cycle not found"));
        }

}


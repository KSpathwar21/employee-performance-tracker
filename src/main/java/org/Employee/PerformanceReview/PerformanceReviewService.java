package org.Employee.PerformanceReview;

import org.Employee.Employee.Employee;
import org.Employee.Employee.EmployeeRepository;
import org.Employee.Employee.EmployeeService;
import org.Employee.PerformanceReview.DTO.PerformanceReviewRequestDTO;
import org.Employee.PerformanceReview.DTO.PerformanceReviewResponseDTO;
import org.Employee.ReviewCycle.ReviewCycle;
import org.Employee.ReviewCycle.ReviewCycleRepository;
import org.Employee.ReviewCycle.ReviewCycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PerformanceReviewService {

    @Autowired
    private PerformanceReviewRepository repo;
    @Autowired
    private EmployeeService employeeService;   // ✅ changed

    @Autowired
    private ReviewCycleService cycleService;

    public PerformanceReview submit(PerformanceReviewRequestDTO req) {

        Employee emp = employeeService.getByIdOrThrow(req.getEmployeeId());
        ReviewCycle cycle = cycleService.getByIdOrThrow(req.getCycleId());

        PerformanceReview pr = new PerformanceReview();
        pr.setEmployee(emp);
        pr.setReviewCycle(cycle);
        pr.setRating(req.getRating());
        pr.setReviewerNotes(req.getReviewerNotes());
        pr.setSubmittedAt(LocalDateTime.now());

        return repo.save(pr);
    }
    public List<PerformanceReviewResponseDTO> getEmployeeReviews(Long employeeId) {
        Employee employee = employeeService.getByIdOrThrow(employeeId);
        List<PerformanceReview> reviews = repo.findByEmployeeId(employeeId);

        return reviews.stream().map(pr -> {
            PerformanceReviewResponseDTO dto = new PerformanceReviewResponseDTO();

            dto.setId(pr.getId());
            dto.setRating(pr.getRating());
            dto.setReviewerNotes(pr.getReviewerNotes());
            dto.setSubmittedAt(pr.getSubmittedAt());

            dto.setEmployeeName(pr.getEmployee().getName());
            dto.setCycleName(pr.getReviewCycle().getName());

            return dto;
        }).toList();
    }

    public Double getAverageRating(Long cycleId) {
        return repo.getAverageRating(cycleId);
    }

    public List<Object[]> getTopPerformer(Long cycleId) {
        return repo.getTopPerformer(cycleId);
    }

}

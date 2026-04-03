package org.Employee.PerformanceReview;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.Employee.Employee.Employee;
import org.Employee.ReviewCycle.ReviewCycle;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "performance_review",
        indexes = {
        @Index(name = "idx_emp_cycle", columnList = "employee_id, review_cycle_id"),
                @Index(name = "idx_cycle", columnList = "review_cycle_id")})
@Getter
@Setter
public class PerformanceReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "perf_review_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "review_cycle_id", nullable = false)
    private ReviewCycle reviewCycle;

    @Column(name = "rating", nullable = false)
    private Integer rating;

    @Column(name = "reviewer_notes")
    private String reviewerNotes;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @CreationTimestamp
    @Column(name="created_at")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;


}

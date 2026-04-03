package org.Employee.Goal;

import jakarta.persistence.*;
import lombok.*;
import org.Employee.Employee.Employee;
import org.Employee.ReviewCycle.ReviewCycle;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "goals",
        indexes = {
                @Index(name = "idx_goal_cycle", columnList = "review_cycle_id"),
                @Index(name = "idx_goal_emp", columnList = "employee_id")
        })
@Getter
@Setter
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "goal_id")
    private Long id;

    @JoinColumn(name = "employee_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private Employee employee;

    @JoinColumn(name = "review_cycle_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private ReviewCycle reviewCycle;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "goal_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private GoalStatus status;

    @CreationTimestamp
    @Column(name="created_at")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}

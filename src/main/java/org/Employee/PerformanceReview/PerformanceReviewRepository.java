package org.Employee.PerformanceReview;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {

    @Query("""
    SELECT pr FROM PerformanceReview pr
    JOIN FETCH pr.reviewCycle
    WHERE pr.employee.id = :employeeId
    """)
    List<PerformanceReview> findByEmployeeId(Long employeeId);

    @Query("""
    SELECT AVG(pr.rating)
    FROM PerformanceReview pr
    WHERE pr.reviewCycle.id = :cycleId
    """)
    Double getAverageRating(Long cycleId);

    @Query("""
    SELECT pr.employee.id, AVG(pr.rating)
    FROM PerformanceReview pr
    WHERE pr.reviewCycle.id = :cycleId
    GROUP BY pr.employee.id
    ORDER BY AVG(pr.rating) DESC
    """)
    List<Object[]> getTopPerformer(Long cycleId);
}

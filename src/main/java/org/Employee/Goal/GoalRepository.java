package org.Employee.Goal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface GoalRepository extends JpaRepository<Goal, Long> {

    @Query("""
    SELECT SUM(CASE WHEN g.status = 'COMPLETED' THEN 1 ELSE 0 END),
    SUM(CASE WHEN g.status = 'MISSED' THEN 1 ELSE 0 END)
    FROM Goal g
    WHERE g.reviewCycle.id = :cycleId
    """)
    Object getGoalStats(Long cycleId);
}

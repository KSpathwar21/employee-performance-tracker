package org.Employee.ReviewCycle;

import org.Employee.Goal.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReviewCycleRepository extends JpaRepository<ReviewCycle, Long> {

    Optional<ReviewCycle> findByName(String name);
}

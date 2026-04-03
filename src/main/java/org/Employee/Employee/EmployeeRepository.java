package org.Employee.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
    SELECT e FROM Employee e
    JOIN PerformanceReview pr ON pr.employee.id = e.id
    WHERE e.department = :department
    GROUP BY e.id
    HAVING AVG(pr.rating) >= :minRating
    """)
    List<Employee> filterEmployees(String department, Double minRating);
}

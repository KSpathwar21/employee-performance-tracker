package org.Employee.Goal;

import org.Employee.Employee.Employee;
import org.Employee.Employee.EmployeeRepository;
import org.Employee.Employee.EmployeeService;
import org.Employee.Goal.DTO.GoalRequestDTO;
import org.Employee.ReviewCycle.ReviewCycle;
import org.Employee.ReviewCycle.ReviewCycleRepository;
import org.Employee.ReviewCycle.ReviewCycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GoalService {

    @Autowired
    private GoalRepository repo;
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private ReviewCycleService cycleService;

    public Goal create(GoalRequestDTO req) {

        Employee emp = employeeService.getByIdOrThrow(req.getEmployeeId());
        ReviewCycle cycle = cycleService.getByIdOrThrow(req.getCycleId());

        Goal goal = new Goal();
        goal.setEmployee(emp);
        goal.setReviewCycle(cycle);
        goal.setTitle(req.getTitle());
        goal.setStatus(req.getStatus());

        return repo.save(goal);
    }

    public Object getGoalStats(Long cycleId) {
        return repo.getGoalStats(cycleId);
    }
}

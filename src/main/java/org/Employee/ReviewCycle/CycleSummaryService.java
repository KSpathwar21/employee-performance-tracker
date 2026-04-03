package org.Employee.ReviewCycle;

import org.Employee.Employee.EmployeeService;
import org.Employee.Goal.GoalRepository;
import org.Employee.Goal.GoalService;
import org.Employee.PerformanceReview.PerformanceReviewRepository;
import org.Employee.PerformanceReview.PerformanceReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CycleSummaryService {
    @Autowired
    private PerformanceReviewService performanceReviewService;

    @Autowired
    private GoalService goalService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ReviewCycleService cycleService;

    public Map<String, Object> getSummary(Long cycleId) {

        ReviewCycle cycle = cycleService.getByIdOrThrow(cycleId);

        Double avg = performanceReviewService.getAverageRating(cycleId);

        List<Object[]> top = performanceReviewService.getTopPerformer(cycleId);

        Long topEmpId = null;
        if (!top.isEmpty()) {
            Object[] row = top.get(0);
            topEmpId = ((Number) row[0]).longValue();
        }

        String topName = null;
        if (topEmpId != null) {
            topName = employeeService.getByIdOrThrow(topEmpId).getName();
        }

        // ✅ FIXED PART
        Object result = goalService.getGoalStats(cycleId);
        Object[] goalStats = (Object[]) result;

        Long completed = goalStats[0] != null
                ? ((Number) goalStats[0]).longValue()
                : 0L;

        Long missed = goalStats[1] != null
                ? ((Number) goalStats[1]).longValue()
                : 0L;

        Map<String, Object> res = new HashMap<>();
        res.put("cycleName", cycle.getName());
        res.put("averageRating", avg != null ? avg : 0.0);
        res.put("topPerformer", topName);
        res.put("completedGoals", completed);
        res.put("missedGoals", missed);

        return res;
    }
}

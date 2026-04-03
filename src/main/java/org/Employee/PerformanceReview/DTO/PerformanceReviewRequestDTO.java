package org.Employee.PerformanceReview.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PerformanceReviewRequestDTO {

    @NotNull
    private Long employeeId;

    @NotNull
    private Long cycleId;

    @Min(1)
    @Max(5)
    private Integer rating;

    private String reviewerNotes;
}

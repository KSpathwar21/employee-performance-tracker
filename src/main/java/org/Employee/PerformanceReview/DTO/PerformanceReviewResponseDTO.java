package org.Employee.PerformanceReview.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PerformanceReviewResponseDTO {

    private Long id;
    private Integer rating;
    private String reviewerNotes;
    private LocalDateTime submittedAt;

    private String employeeName;
    private String cycleName;
}

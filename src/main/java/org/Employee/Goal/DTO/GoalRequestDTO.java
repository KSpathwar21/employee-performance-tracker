package org.Employee.Goal.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.Employee.Goal.GoalStatus;

@Getter
@Setter
public class GoalRequestDTO {

    @NotNull
    private Long employeeId;

    @NotNull
    private Long cycleId;

    @NotBlank
    private String title;

    @NotNull
    private GoalStatus status;
}

package org.Employee.Employee.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String department;

    private String role;

    @NotNull
    private LocalDate joiningDate;
}

package com.employee.management.dto.employee;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeEvaluateDto {

    @Min(value = 0, message = "minimum score must be 0")
    @Max(value = 100, message = "maximum score must be 100")
    private Integer score;
}

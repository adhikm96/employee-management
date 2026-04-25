package com.employee.management.dto.employee;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HrEmployeeResDto extends EmployeeResDto{

    private Integer score;
    private Integer salary;
}

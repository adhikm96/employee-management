package com.employee.management.dto.employee;

import com.employee.management.entity.Project;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class PmEmployeeResDto extends EmployeeResDto{

    private List<Project> projects;
}

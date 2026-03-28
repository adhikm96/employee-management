package com.employee.management.dto.employee;

import com.employee.management.entity.Project;
import com.employee.management.enums.Role;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
public class EmployeeResDto {

    private UUID id;
    private String email;
    private String name;
    private String team;
    private Role role;
    private String gender;
    private LocalDate birthDate;
    private String position;
    private LocalDate recruitmentDate;
}

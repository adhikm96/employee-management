package com.employee.management.dto.employee;

import com.employee.management.enums.Role;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class EmployeeCreateDto {

    @NotBlank(message = "email is required")
    @NotNull(message = "email is required")
    @Email
    private String email;

    @NotBlank(message = "name is required")
    @NotNull(message = "name is required")
    @Size(max = 100, message = "max 100 characters allowed")
    private String name;

    @NotBlank(message = "team is required")
    @NotNull(message = "team is required")
    @Size(max = 100, message = "max 100 characters allowed")
    private String team;

    @NotNull(message = "role is required")
    private Role role;

    private String gender;
    private LocalDate birthDate;

    @Size(max = 100, message = "max 100 characters allowed")
    private String position;
    private LocalDate recruitmentDate;

}

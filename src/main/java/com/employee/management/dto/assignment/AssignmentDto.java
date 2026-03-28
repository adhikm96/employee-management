package com.employee.management.dto.assignment;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
public class AssignmentDto {

    @NotNull
    private UUID employeeId;

    @NotNull(message = "projectIds cannot be null")
    @Size(min = 1, message = "at least 1 project id is required")
    private List<UUID> projectIds;
}

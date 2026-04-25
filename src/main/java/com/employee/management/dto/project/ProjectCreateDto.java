package com.employee.management.dto.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@NoArgsConstructor
public class ProjectCreateDto {

    @NotBlank(message = "name is required")
    @NotNull(message = "name is required")
    @Size(max = 100, message = "max 100 characters allowed")
    private String name;

    @URL(message = "invalid URL format")
    private String repo;

}

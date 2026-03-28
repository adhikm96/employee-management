package com.employee.management.dto.project;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class ProjectResDto {

    private UUID id;
    private String name;
    private String repo;
}

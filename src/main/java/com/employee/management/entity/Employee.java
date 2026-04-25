package com.employee.management.entity;


import com.employee.management.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
public class Employee {


    @Id
    @GeneratedValue
    @Column(name = "id", columnDefinition = "BINARY(16)", nullable = false, updatable = false)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String email;
    private String name;

    private LocalDate birthDate;
    private String position;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private LocalDate recruitmentDate;
    private String gender;

    @Min(0) @Max(100)
    private Integer score = 0;

    @Min(0)
    private Integer salary = 0;

    private String team;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    private List<Project> projects = new ArrayList<>();

    public void addAllProject(List<Project> projectList) {
        projects.addAll(projectList);
        projectList.forEach(project -> project.setEmployee(this));
    }

}

package com.employee.management.controller;

import com.employee.management.dto.project.ProjectCreateDto;
import com.employee.management.dto.project.ProjectResDto;
import com.employee.management.entity.Project;
import com.employee.management.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/project")
public class ProjectController {

    private final ProjectService projectService;


    @PostMapping
    @PreAuthorize("hasRole('PROJECT_MANAGER')")
    ResponseEntity<ProjectResDto> createProject(@RequestBody @Valid ProjectCreateDto body){
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.create(body));
    }

    @GetMapping
    @PreAuthorize("hasRole('PROJECT_MANAGER')")
    ResponseEntity<Page<Project>> getProjectList(@RequestParam Optional<Integer> pageSize, @RequestParam Optional<Integer> pageNumber){
        return ResponseEntity.ok(projectService.getProjects(pageSize, pageNumber));
    }


}

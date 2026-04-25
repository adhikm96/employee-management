package com.employee.management.controller;

import com.employee.management.dto.assignment.AssignmentDto;
import com.employee.management.service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;


    @PostMapping("/assign")
    @PreAuthorize("hasRole('PROJECT_MANAGER')")
    ResponseEntity<String> assignProject(@RequestBody @Valid AssignmentDto body){
        return ResponseEntity.ok(assignmentService.assign(body));
    }

    @DeleteMapping("/un-assign")
    @PreAuthorize("hasRole('PROJECT_MANAGER')")
    ResponseEntity<String> unAssignProject(@RequestBody @Valid AssignmentDto body){
        return ResponseEntity.ok(assignmentService.unAssign(body));
    }


}

package com.employee.management.controller;

import com.employee.management.dto.employee.EmployeeCreateDto;
import com.employee.management.dto.employee.EmployeeEvaluateDto;
import com.employee.management.dto.employee.EmployeeResDto;
import com.employee.management.entity.Employee;
import com.employee.management.enums.Role;
import com.employee.management.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;


    @PostMapping
    @PreAuthorize("hasRole('HR')")
    ResponseEntity<EmployeeResDto> createEmployee(@RequestBody @Valid EmployeeCreateDto body){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(body));
    }

    @GetMapping("/profile")
    ResponseEntity<Employee> getProfile(){
        return ResponseEntity.ok(employeeService.profile());
    }

    @GetMapping("/{empId}")
    @PreAuthorize("hasRole('HR') or hasRole('PROJECT_MANAGER')")
    ResponseEntity<EmployeeResDto> getEmployee(@PathVariable UUID empId){
        return ResponseEntity.ok(employeeService.getById(empId));
    }

    @GetMapping
    @PreAuthorize("hasRole('HR') or hasRole('PROJECT_MANAGER')")
    ResponseEntity<Page<EmployeeResDto>> getEmployeeList(@RequestParam Optional<String> name,
                                                   @RequestParam Optional<Role> role,
                                                   @RequestParam Optional<UUID> projectId,
                                                   @RequestParam Optional<Integer> pageSize,
                                                   @RequestParam Optional<Integer> pageNumber){
        return ResponseEntity.ok(employeeService.getEmployees(name, role, projectId, pageSize, pageNumber));
    }

    @PatchMapping("/{empId}/evaluate")
    @PreAuthorize("hasRole('HR')")
    ResponseEntity<String> evaluateEmployee(@PathVariable UUID empId, @RequestBody @Valid EmployeeEvaluateDto body){
        return ResponseEntity.ok(employeeService.evaluate(empId, body));
    }

}

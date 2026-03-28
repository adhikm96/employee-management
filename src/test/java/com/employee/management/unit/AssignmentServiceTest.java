package com.employee.management.unit;

import com.employee.management.dto.assignment.AssignmentDto;
import com.employee.management.entity.Employee;
import com.employee.management.entity.Project;
import com.employee.management.enums.Role;
import com.employee.management.exception.NotFoundException;
import com.employee.management.repository.EmployeeRepo;
import com.employee.management.repository.ProjectRepo;
import com.employee.management.service.AssignmentService;
import com.employee.management.utils.ConstantUtils;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AssignmentServiceTest {

    @Mock
    private ProjectRepo projectRepo;

    @Mock
    private EmployeeRepo employeeRepo;

    @InjectMocks
    private AssignmentService assignmentService;

    @Spy
    private ModelMapper modelMapper;

    private static Employee emp;
    private static Project project;

    @BeforeAll
    static void beforeAll() {
        emp = new Employee();
        emp.setRole(Role.PROJECT_MANAGER);
        emp.setEmail("test4@gmail.com");
        emp.setName("Test4");
        emp.setPosition("Fullstack Developer");
        emp.setTeam("Team D");
        emp.setRecruitmentDate(LocalDate.now());
        emp.setBirthDate(LocalDate.now().minusYears(35));
        emp.setSalary(80000);
        emp.setScore(95);
        emp.setGender("Male");

        project = new Project();
        project.setName("Project Name");
        project.setRepo("http://exmaple.com");
    }

    @Test
    void testAssignmentServiceAssignMethod() {
        when(employeeRepo.findById(any(UUID.class))).thenReturn(Optional.ofNullable(emp));
        when(projectRepo.findAllByIdIn(any(List.class))).thenReturn(Collections.singletonList(project));
        when(employeeRepo.save(any(Employee.class))).thenReturn(emp);
        AssignmentDto dto = new AssignmentDto();
        dto.setEmployeeId(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"));
        dto.setProjectIds(Collections.singletonList(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40")));
        String result = assignmentService.assign(dto);
        assertEquals(ConstantUtils.OK, result);
    }

    @Test
    void testAssignmentServiceUnAssignMethod() {
        when(projectRepo.UpdateAllByIdInAndEmployeeId(any(List.class), any(UUID.class))).thenReturn(1);
        when(employeeRepo.existsById(any(UUID.class))).thenReturn(true);

        AssignmentDto dto = new AssignmentDto();
        dto.setEmployeeId(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"));
        dto.setProjectIds(Collections.singletonList(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40")));
        String result = assignmentService.unAssign(dto);
        assertEquals(ConstantUtils.OK, result);

        when(projectRepo.UpdateAllByIdInAndEmployeeId(any(List.class), any(UUID.class))).thenReturn(0);
        NotFoundException exception1 = assertThrows(NotFoundException.class, () -> {
            assignmentService.unAssign(dto);
        });

        assertEquals("projects not found", exception1.getMessage());

        when(employeeRepo.existsById(any(UUID.class))).thenReturn(false);
        NotFoundException exception2 = assertThrows(NotFoundException.class, () -> {
            assignmentService.unAssign(dto);
        });

        assertEquals("employee not found", exception2.getMessage());
    }

}

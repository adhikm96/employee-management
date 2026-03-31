package com.employee.management.unit;

import com.employee.management.dto.employee.EmployeeCreateDto;
import com.employee.management.dto.employee.EmployeeEvaluateDto;
import com.employee.management.dto.employee.EmployeeResDto;
import com.employee.management.dto.employee.HrEmployeeResDto;
import com.employee.management.entity.Employee;
import com.employee.management.enums.Role;
import com.employee.management.exception.NotFoundException;
import com.employee.management.repository.EmployeeRepo;
import com.employee.management.service.EmployeeService;
import com.employee.management.service.RedisService;
import com.employee.management.service.SecurityUtils;
import com.employee.management.utils.ConstantUtils;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepo employeeRepo;

    @InjectMocks
    private EmployeeService employeeService;

    @Spy
    private ModelMapper modelMapper;

    @Mock
    private RedisService redisService;

    private static Employee emp;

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
    }

    @Test
    void testEmployeeServiceCreateMethod() {
        EmployeeCreateDto dto = new EmployeeCreateDto();
        dto.setRole(emp.getRole());
        dto.setEmail(emp.getEmail());
        dto.setName(emp.getName());
        dto.setPosition(emp.getPosition());
        dto.setTeam(emp.getTeam());
        dto.setRecruitmentDate(emp.getRecruitmentDate());
        dto.setBirthDate(emp.getBirthDate());
        dto.setGender(emp.getGender());

        when(employeeRepo.save(any(Employee.class))).thenReturn(emp);

        EmployeeResDto result = employeeService.create(dto);

        assertEquals(dto.getName(), result.getName());
    }

    @Test
    void testEmployeeServiceGetEmployeeByEmailMethod() {
        when(employeeRepo.findByEmail(any(String.class))).thenReturn(Optional.ofNullable(emp));
        Employee result = employeeService.getEmployeeByEmail(emp.getEmail());
        assertEquals(emp.getEmail(), result.getEmail());
    }

    @Test
    void testEmployeeServiceGetRoleByEmailMethod() {
        when(employeeRepo.findRoleByEmail(any())).thenReturn(emp.getRole().name());
        String result = employeeService.getRoleByEmail(emp.getEmail());
        assertEquals(emp.getRole().name(), result);
    }

    @Test
    void testEmployeeServiceGetByIdMethod() {
        when(employeeRepo.findById(any(UUID.class))).thenReturn(Optional.ofNullable(emp));
        try (MockedStatic<SecurityUtils> mocked = mockStatic(SecurityUtils.class)) {
            mocked.when(SecurityUtils::getCurrentEmployeeRole).thenReturn("ROLE_" + Role.HR);
            EmployeeResDto result = employeeService.getById(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"));
            assertEquals(emp.getName(), result.getName());

            when(employeeRepo.findById(any(UUID.class))).thenReturn(Optional.empty());
            NotFoundException exception = assertThrows(NotFoundException.class, () -> {
                employeeService.getById(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"));
            });
            assertEquals("employee not found", exception.getMessage());
        }
    }

    @Test
    void testEmployeeServiceGetEmployeesMethod() {
        Optional<String> name = Optional.of(emp.getName());
        Optional<Role> role = Optional.of(Role.DEVELOPER);
        Optional<UUID> projectId = Optional.empty();
        Optional<Integer> pageSize = Optional.of(5);
        Optional<Integer> pageNumber = Optional.of(0);

        List<Employee> employees = List.of(emp);
        Page<Employee> mockPage = new PageImpl<>(employees);

        when(employeeRepo.findAll((Specification<Employee>) any(), any(Pageable.class))).thenReturn(mockPage);

        try (MockedStatic<SecurityUtils> mocked = mockStatic(SecurityUtils.class)) {
            mocked.when(SecurityUtils::getCurrentEmployeeRole).thenReturn("ROLE_" + Role.HR);
            Page<EmployeeResDto> result = employeeService.getEmployees(name, role, projectId, pageSize, pageNumber);

            assertEquals(1, result.getContent().size());
            assertEquals(emp.getName(), result.getContent().get(0).getName());
        }
    }

    @Test
    void testEmployeeServiceEvaluateMethod() {
        EmployeeEvaluateDto dto = new EmployeeEvaluateDto();
        dto.setScore(50);

        when(employeeRepo.updateEmployeeScore(any(UUID.class), any(Integer.class))).thenReturn(1);

        String result = employeeService.evaluate(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"), dto);

        assertEquals(ConstantUtils.OK, result);

        when(employeeRepo.updateEmployeeScore(any(UUID.class), any(Integer.class))).thenReturn(0);

        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            employeeService.evaluate(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"), dto);
        });

        assertEquals("employee not found", exception.getMessage());
    }

    @Test
    void testEmployeeServiceProfileMethod() {
        when(employeeRepo.findById(any(UUID.class))).thenReturn(Optional.ofNullable(emp));
        try (MockedStatic<SecurityUtils> mocked = mockStatic(SecurityUtils.class)) {
            mocked.when(SecurityUtils::getCurrentEmployeeEmail).thenReturn(emp.getEmail());
            mocked.when(SecurityUtils::getCurrentEmployeeRole).thenReturn("ROLE_" + Role.HR);

            EmployeeResDto result1 = employeeService.getById(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"));
            assertEquals(emp.getName(), result1.getName());

            when(employeeRepo.findById(any(UUID.class))).thenReturn(Optional.empty());
            NotFoundException exception = assertThrows(NotFoundException.class, () -> {
                employeeService.getById(UUID.fromString("c30c8e28-2bcc-465c-8b02-f1243142db40"));
            });

            assertEquals("employee not found", exception.getMessage());
        }
    }

}

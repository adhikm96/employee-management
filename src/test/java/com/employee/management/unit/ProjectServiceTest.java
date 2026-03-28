package com.employee.management.unit;

import com.employee.management.dto.employee.EmployeeCreateDto;
import com.employee.management.dto.employee.EmployeeEvaluateDto;
import com.employee.management.dto.employee.EmployeeResDto;
import com.employee.management.dto.project.ProjectCreateDto;
import com.employee.management.dto.project.ProjectResDto;
import com.employee.management.entity.Employee;
import com.employee.management.entity.Project;
import com.employee.management.enums.Role;
import com.employee.management.exception.NotFoundException;
import com.employee.management.repository.EmployeeRepo;
import com.employee.management.repository.ProjectRepo;
import com.employee.management.service.EmployeeService;
import com.employee.management.service.ProjectService;
import com.employee.management.service.SecurityUtils;
import com.employee.management.utils.ConstantUtils;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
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
public class ProjectServiceTest {

    @Mock
    private ProjectRepo projectRepo;

    @InjectMocks
    private ProjectService projectService;

    @Spy
    private ModelMapper modelMapper;

    private static Project project;

    @BeforeAll
    static void beforeAll() {
        project = new Project();
        project.setName("Project Name");
        project.setRepo("http://exmaple.com");
    }

    @Test
    void testProjectServiceCreateMethod() {
        ProjectCreateDto dto = new ProjectCreateDto();
        dto.setName(project.getName());
        dto.setRepo(project.getRepo());

        when(projectRepo.save(any(Project.class))).thenReturn(project);

        ProjectResDto result = projectService.create(dto);
        assertEquals(dto.getName(), result.getName());
    }

    @Test
    void testProjectServiceGetProjectsMethod() {
        Optional<Integer> pageSize = Optional.of(5);
        Optional<Integer> pageNumber = Optional.of(0);

        List<Project> projects = List.of(project);
        Page<Project> mockPage = new PageImpl<>(projects);

        when(projectRepo.findAll(any(Pageable.class))).thenReturn(mockPage);

        Page<Project> result = projectService.getProjects(pageSize, pageNumber);

        assertEquals(1, result.getContent().size());
        assertEquals(project.getName(), result.getContent().get(0).getName());
    }



}

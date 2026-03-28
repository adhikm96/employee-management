package com.employee.management;

import com.employee.management.entity.Employee;
import com.employee.management.entity.Project;
import com.employee.management.enums.Role;
import com.employee.management.repository.EmployeeRepo;
import com.employee.management.repository.ProjectRepo;
import com.employee.management.util.UtilTestService;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.restdocs.AutoConfigureRestDocs;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.restdocs.RestDocumentationExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.shaded.org.checkerframework.checker.units.qual.C;

import java.time.LocalDate;
import java.util.Collections;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureRestDocs(outputDir = "target/generated-snippets")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(MyTestConfiguration.class)
public class BaseTest {

    @Autowired
    protected EmployeeRepo employeeRepo;

    @Autowired
    protected ProjectRepo projectRepo;

    @Autowired
    protected MySQLContainer mySQLContainer;

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected UtilTestService utilTestService;

    protected Employee hrEmployee;
    protected Employee devEmployee;
    protected Employee pmEmployee;

    protected Project project;


    @BeforeAll
    void setEmployee(){
        createEmployees();
    }

    @AfterAll
    void deleteEmployee(){
        projectRepo.deleteAll();
        employeeRepo.deleteAll();
    }

    protected void createEmployees(){
        project = new Project();
        project.setName("Project 1");
        project.setRepo("http://exmaple1.com");
        projectRepo.save(project);

        Employee emp1 = new Employee();
        emp1.setRole(Role.HR);
        emp1.setEmail("test1@gmail.com");
        emp1.setName("Test1");
        emp1.setPosition("HR");
        emp1.setTeam("Team A");
        emp1.setRecruitmentDate(LocalDate.now());
        emp1.setBirthDate(LocalDate.now().minusYears(30));
        emp1.setSalary(30000);
        emp1.setScore(90);
        emp1.setGender("Male");
        hrEmployee = employeeRepo.save(emp1);

        Employee emp2 = new Employee();
        emp2.setRole(Role.DEVELOPER);
        emp2.setEmail("test2@gmail.com");
        emp2.setName("Test2");
        emp2.setPosition("Java Developer");
        emp2.setTeam("Team B");
        emp2.setRecruitmentDate(LocalDate.now());
        emp2.setBirthDate(LocalDate.now().minusYears(20));
        emp2.setSalary(50000);
        emp2.setScore(80);
        emp2.setGender("Female");
        emp2.setProjects(Collections.singletonList(project));
        devEmployee = employeeRepo.save(emp2);

        project.setEmployee(emp2);
        projectRepo.save(project);

        Employee emp3 = new Employee();
        emp3.setRole(Role.PROJECT_MANAGER);
        emp3.setEmail("test3@gmail.com");
        emp3.setName("Test3");
        emp3.setPosition("Fullstack Developer");
        emp3.setTeam("Team C");
        emp3.setRecruitmentDate(LocalDate.now());
        emp3.setBirthDate(LocalDate.now().minusYears(35));
        emp3.setSalary(80000);
        emp3.setScore(95);
        emp3.setGender("Male");
        pmEmployee = employeeRepo.save(emp3);
    }
}

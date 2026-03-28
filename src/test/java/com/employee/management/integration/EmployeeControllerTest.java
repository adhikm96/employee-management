package com.employee.management.integration;

import com.employee.management.BaseTest;
import com.employee.management.dto.employee.EmployeeCreateDto;
import com.employee.management.dto.employee.EmployeeEvaluateDto;
import com.employee.management.enums.Role;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.*;
import static org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath;
import static org.springframework.restdocs.payload.PayloadDocumentation.requestFields;
import static org.springframework.restdocs.request.RequestDocumentation.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


public class EmployeeControllerTest extends BaseTest {

    @Test
    void testCreateEmployee() throws Exception {
        EmployeeCreateDto dto = new EmployeeCreateDto();
        dto.setEmail("john.doe@test.com");
        dto.setName("John Doe");
        dto.setTeam("Production");
        dto.setRole(Role.DEVELOPER);
        dto.setGender("Male");
        dto.setBirthDate(LocalDate.of(1995, 5, 20));
        dto.setPosition("Backend Developer");
        dto.setRecruitmentDate(LocalDate.of(2026, 3, 27));

        mockMvc.perform(utilTestService.setUp(post("/api/v1/employee"), dto, hrEmployee))
                .andExpect(status().isCreated())
                .andDo(document("create-employee-by-hr",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        requestFields(
                                fieldWithPath("email").description("Employee email address"),
                                fieldWithPath("name").description("Employee full name"),
                                fieldWithPath("team").description("Team name"),
                                fieldWithPath("role").description("Employee role (ENUM)"),
                                fieldWithPath("gender").optional().description("Gender of employee"),
                                fieldWithPath("birthDate").optional().description("Birth date (YYYY-MM-DD)"),
                                fieldWithPath("position").optional().description("Job position"),
                                fieldWithPath("recruitmentDate").optional().description("Recruitment date (YYYY-MM-DD)")
                        )
                ));
        assertEquals(employeeRepo.findByEmail(dto.getEmail()).get().getEmail(), dto.getEmail());


        mockMvc.perform(utilTestService.setUp(post("/api/v1/employee"), dto, pmEmployee))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("message", Matchers.is("Access Denied")))
                .andDo(document("create-employee-by-project-manager", preprocessRequest(prettyPrint())));

        mockMvc.perform(utilTestService.setUp(post("/api/v1/employee"), dto, devEmployee))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("message", Matchers.is("Access Denied")))
                .andDo(document("create-employee-by-developer", preprocessRequest(prettyPrint())));
    }

    @Test
    void testEmployeeProfile() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee/profile"), devEmployee))
                .andExpect(status().isOk())
                .andExpect(jsonPath("id", Matchers.is(devEmployee.getId().toString())))
                .andExpect(jsonPath("email", Matchers.is(devEmployee.getEmail())))
                .andExpect(jsonPath("name", Matchers.is(devEmployee.getName())))
                .andExpect(jsonPath("team", Matchers.is(devEmployee.getTeam())))
                .andExpect(jsonPath("role", Matchers.is(devEmployee.getRole().name())))
                .andExpect(jsonPath("gender", Matchers.is(devEmployee.getGender())))
                .andExpect(jsonPath("birthDate", Matchers.is(devEmployee.getBirthDate().toString())))
                .andExpect(jsonPath("position", Matchers.is(devEmployee.getPosition())))
                .andExpect(jsonPath("recruitmentDate", Matchers.is(devEmployee.getRecruitmentDate().toString())))
                .andExpect(jsonPath("score", Matchers.is(devEmployee.getScore())))
                .andExpect(jsonPath("salary", Matchers.is(devEmployee.getSalary())))
                .andExpect(jsonPath("projects[0].name", Matchers.is(devEmployee.getProjects().get(0).getName())))
                .andDo(document("employee-profile",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint())
                ));
    }

    @Test
    void testEmployeeByIdByPm() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee/{id}", devEmployee.getId().toString()), pmEmployee))
                .andExpect(status().isOk())
                .andExpect(jsonPath("id", Matchers.is(devEmployee.getId().toString())))
                .andExpect(jsonPath("email", Matchers.is(devEmployee.getEmail())))
                .andExpect(jsonPath("name", Matchers.is(devEmployee.getName())))
                .andExpect(jsonPath("team", Matchers.is(devEmployee.getTeam())))
                .andExpect(jsonPath("role", Matchers.is(devEmployee.getRole().name())))
                .andExpect(jsonPath("gender", Matchers.is(devEmployee.getGender())))
                .andExpect(jsonPath("birthDate", Matchers.is(devEmployee.getBirthDate().toString())))
                .andExpect(jsonPath("position", Matchers.is(devEmployee.getPosition())))
                .andExpect(jsonPath("recruitmentDate", Matchers.is(devEmployee.getRecruitmentDate().toString())))
                .andExpect(jsonPath("projects[0].name", Matchers.is(devEmployee.getProjects().get(0).getName())))
                .andDo(document("employee-by-id-by-project-manager",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        pathParameters(parameterWithName("id").description("Id of employee"))
                ));
    }

    @Test
    void testEmployeeByIdByHr() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee/{id}", devEmployee.getId().toString()), hrEmployee))
                .andExpect(status().isOk())
                .andExpect(jsonPath("id", Matchers.is(devEmployee.getId().toString())))
                .andExpect(jsonPath("email", Matchers.is(devEmployee.getEmail())))
                .andExpect(jsonPath("name", Matchers.is(devEmployee.getName())))
                .andExpect(jsonPath("team", Matchers.is(devEmployee.getTeam())))
                .andExpect(jsonPath("role", Matchers.is(devEmployee.getRole().name())))
                .andExpect(jsonPath("gender", Matchers.is(devEmployee.getGender())))
                .andExpect(jsonPath("birthDate", Matchers.is(devEmployee.getBirthDate().toString())))
                .andExpect(jsonPath("position", Matchers.is(devEmployee.getPosition())))
                .andExpect(jsonPath("recruitmentDate", Matchers.is(devEmployee.getRecruitmentDate().toString())))
                .andExpect(jsonPath("score", Matchers.is(devEmployee.getScore())))
                .andExpect(jsonPath("salary", Matchers.is(devEmployee.getSalary())))
                .andDo(document("employee-by-id-by-hr",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        pathParameters(parameterWithName("id").description("Id of employee"))
                ));
    }

    @Test
    void testEmployeeByIdByDeveloper() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee/{id}", pmEmployee.getId().toString()), devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("employee-by-id-by-developer", preprocessResponse(prettyPrint())));
    }

    @Test
    void testEmployeesByHr() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee")
                                .param("name", "Test2")
                                .param("role", "DEVELOPER")
                                .param("projectId", devEmployee.getProjects().get(0).getId().toString())
                                .param("pageSize", "10")
                                .param("pageNumber", "0")
                        , hrEmployee))
                .andExpect(status().isOk())
                .andExpect(jsonPath("content[0].id", Matchers.is(devEmployee.getId().toString())))
                .andExpect(jsonPath("content[0].email", Matchers.is(devEmployee.getEmail())))
                .andExpect(jsonPath("content[0].name", Matchers.is(devEmployee.getName())))
                .andExpect(jsonPath("content[0].team", Matchers.is(devEmployee.getTeam())))
                .andExpect(jsonPath("content[0].role", Matchers.is(devEmployee.getRole().name())))
                .andExpect(jsonPath("content[0].gender", Matchers.is(devEmployee.getGender())))
                .andExpect(jsonPath("content[0].birthDate", Matchers.is(devEmployee.getBirthDate().toString())))
                .andExpect(jsonPath("content[0].position", Matchers.is(devEmployee.getPosition())))
                .andExpect(jsonPath("content[0].recruitmentDate", Matchers.is(devEmployee.getRecruitmentDate().toString())))
                .andExpect(jsonPath("content[0].score", Matchers.is(devEmployee.getScore())))
                .andExpect(jsonPath("content[0].salary", Matchers.is(devEmployee.getSalary())))
                .andDo(document("get-employees-by-hr",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        queryParameters(
                                parameterWithName("name").optional().description("Filter by employee name"),
                                parameterWithName("role").optional().description("Filter by employee role"),
                                parameterWithName("projectId").optional().description("Filter by project ID"),
                                parameterWithName("pageSize").description("Number of records per page"),
                                parameterWithName("pageNumber").description("Page number (0-based)")
                        )
                ));
    }

    @Test
    void testEmployeesByPm() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee")
                                .param("name", "Test2")
                                .param("role", "DEVELOPER")
                                .param("projectId", devEmployee.getProjects().get(0).getId().toString())
                                .param("pageSize", "10")
                                .param("pageNumber", "0")
                        , pmEmployee))
                .andExpect(status().isOk())
                .andExpect(jsonPath("content[0].id", Matchers.is(devEmployee.getId().toString())))
                .andExpect(jsonPath("content[0].email", Matchers.is(devEmployee.getEmail())))
                .andExpect(jsonPath("content[0].name", Matchers.is(devEmployee.getName())))
                .andExpect(jsonPath("content[0].team", Matchers.is(devEmployee.getTeam())))
                .andExpect(jsonPath("content[0].role", Matchers.is(devEmployee.getRole().name())))
                .andExpect(jsonPath("content[0].gender", Matchers.is(devEmployee.getGender())))
                .andExpect(jsonPath("content[0].birthDate", Matchers.is(devEmployee.getBirthDate().toString())))
                .andExpect(jsonPath("content[0].position", Matchers.is(devEmployee.getPosition())))
                .andExpect(jsonPath("content[0].recruitmentDate", Matchers.is(devEmployee.getRecruitmentDate().toString())))
                .andDo(document("get-employees-by-project-manager",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        queryParameters(
                                parameterWithName("name").optional().description("Filter by employee name"),
                                parameterWithName("role").optional().description("Filter by employee role"),
                                parameterWithName("projectId").optional().description("Filter by project ID"),
                                parameterWithName("pageSize").description("Number of records per page"),
                                parameterWithName("pageNumber").description("Page number (0-based)")
                        )
                ));
    }

    @Test
    void testEmployeesByDeveloper() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/employee"), devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("get-employees-by-developer", preprocessResponse(prettyPrint())));
    }

    @Test
    @Transactional
    void testEvaluate() throws Exception {
        EmployeeEvaluateDto dto = new EmployeeEvaluateDto();
        dto.setScore(50);

        assertEquals(Integer.valueOf(80), devEmployee.getScore());

        mockMvc.perform(utilTestService.setUp(patch("/api/v1/employee/{id}//evaluate", devEmployee.getId().toString()), dto, hrEmployee))
                .andExpect(status().isOk())
                .andDo(document("employee-evaluate-by-hr",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        requestFields(
                                fieldWithPath("score").description("Score of employee")
                        )
                ));
        assertEquals(employeeRepo.findById(devEmployee.getId()).get().getScore(), dto.getScore());

        mockMvc.perform(utilTestService.setUp(patch("/api/v1/employee/{id}//evaluate", devEmployee.getId().toString()), dto, pmEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("employee-evaluate-by-project-manager", preprocessResponse(prettyPrint())));

        mockMvc.perform(utilTestService.setUp(patch("/api/v1/employee/{id}//evaluate", pmEmployee.getId().toString()), dto, devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("employee-evaluate-by-developer", preprocessResponse(prettyPrint())));
    }
}

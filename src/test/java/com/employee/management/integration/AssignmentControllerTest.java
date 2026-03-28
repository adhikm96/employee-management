package com.employee.management.integration;

import com.employee.management.BaseTest;
import com.employee.management.dto.assignment.AssignmentDto;
import com.employee.management.dto.project.ProjectCreateDto;
import com.employee.management.entity.Project;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.Assert.*;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.*;
import static org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath;
import static org.springframework.restdocs.payload.PayloadDocumentation.requestFields;
import static org.springframework.restdocs.request.RequestDocumentation.parameterWithName;
import static org.springframework.restdocs.request.RequestDocumentation.queryParameters;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


public class AssignmentControllerTest extends BaseTest {

    @Test
    void testAssignProject() throws Exception {
        Project project1 = new Project();
        project1.setName("Project 1");
        project1.setRepo("http:/example1.com");
        projectRepo.save(project1);

        AssignmentDto dto = new AssignmentDto();
        dto.setEmployeeId(devEmployee.getId());
        dto.setProjectIds(Collections.singletonList(project1.getId()));


        mockMvc.perform(utilTestService.setUp(post("/api/v1/assignment/assign"), dto, pmEmployee))
                .andExpect(status().isOk())
                .andDo(document("assign-project-by-project-manager",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        requestFields(
                                fieldWithPath("employeeId").description("Id of employee"),
                                fieldWithPath("projectIds").description("List of project ids")
                        )
                ));
        assertEquals(projectRepo.findById(project1.getId()).get().getEmployee().getId(), devEmployee.getId());

        mockMvc.perform(utilTestService.setUp(post("/api/v1/assignment/assign"), dto, hrEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("assign-project-by-hr", preprocessResponse(prettyPrint())));

        mockMvc.perform(utilTestService.setUp(post("/api/v1/assignment/assign"), dto, devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("assign-project-by-developer", preprocessResponse(prettyPrint())));
    }

    @Test
    void testUnAssignProject() throws Exception {
        Project project2 = new Project();
        project2.setName("Project 2");
        project2.setRepo("http:/example1.com");
        project2.setEmployee(devEmployee);
        projectRepo.save(project2);

        AssignmentDto dto = new AssignmentDto();
        dto.setEmployeeId(devEmployee.getId());
        dto.setProjectIds(Collections.singletonList(project2.getId()));

        mockMvc.perform(utilTestService.setUp(delete("/api/v1/assignment/un-assign"), dto, pmEmployee))
                .andExpect(status().isOk())
                .andDo(document("un-assign-project-by-project-manager",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint())
                ));

        assertNull(projectRepo.findById(project2.getId()).get().getEmployee());

        mockMvc.perform(utilTestService.setUp(delete("/api/v1/assignment/un-assign"), dto, hrEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("un-assign-project-by-hr", preprocessResponse(prettyPrint())));

        mockMvc.perform(utilTestService.setUp(delete("/api/v1/assignment/un-assign"), dto, devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("un-assign-project-by-developer", preprocessResponse(prettyPrint())));
    }

}

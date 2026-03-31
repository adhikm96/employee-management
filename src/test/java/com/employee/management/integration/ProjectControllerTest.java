package com.employee.management.integration;

import com.employee.management.BaseTest;
import com.employee.management.dto.project.ProjectCreateDto;
import com.employee.management.entity.Project;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.*;
import static org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath;
import static org.springframework.restdocs.payload.PayloadDocumentation.requestFields;
import static org.springframework.restdocs.request.RequestDocumentation.parameterWithName;
import static org.springframework.restdocs.request.RequestDocumentation.queryParameters;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


class ProjectControllerTest extends BaseTest {

    @Test
    void testCreateProject() throws Exception {
        ProjectCreateDto dto = new ProjectCreateDto();
        dto.setName("My Project");
        dto.setRepo("http://exmaple.com");


        mockMvc.perform(utilTestService.setUp(post("/api/v1/project"), dto, pmEmployee))
                .andExpect(status().isCreated())
                .andDo(document("create-project-by-project-manager",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        requestFields(
                                fieldWithPath("name").description("Project name"),
                                fieldWithPath("repo").description("Repo url of project")
                        )
                ));

        Optional<Project> res = projectRepo.findByName(dto.getName());
        if (res.isPresent()){
            assertEquals(res.get().getName(),  dto.getName());
            projectRepo.delete(res.get());
        }

        mockMvc.perform(utilTestService.setUp(post("/api/v1/project"), dto, hrEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("create-project-by-hr", preprocessResponse(prettyPrint())));

        mockMvc.perform(utilTestService.setUp(post("/api/v1/project"), dto, devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("create-project-by-developer", preprocessResponse(prettyPrint())));
    }

    @Test
    void testProjects() throws Exception {
        mockMvc.perform(utilTestService.setUp(get("/api/v1/project")
                                .param("pageSize", "10")
                                .param("pageNumber", "0")
                        , pmEmployee))
                .andExpect(status().isOk())
                .andExpect(jsonPath("content[0].name", Matchers.is(project.getName())))
                .andExpect(jsonPath("content[0].repo", Matchers.is(project.getRepo())))
                .andDo(document("get-projects-by-project-manager",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        queryParameters(
                                parameterWithName("pageSize").description("Number of records per page"),
                                parameterWithName("pageNumber").description("Page number (0-based)")
                        )
                ));


        mockMvc.perform(utilTestService.setUp(get("/api/v1/project"), hrEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("get-projects-by-hr", preprocessResponse(prettyPrint())));

        mockMvc.perform(utilTestService.setUp(get("/api/v1/project"), devEmployee))
                .andExpect(status().isForbidden())
                .andDo(document("get-projects-by-developer", preprocessResponse(prettyPrint())));
    }

}

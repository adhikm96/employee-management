package com.employee.management.service;

import com.employee.management.dto.project.ProjectCreateDto;
import com.employee.management.dto.project.ProjectResDto;
import com.employee.management.entity.Project;
import com.employee.management.repository.ProjectRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.employee.management.utils.ConstantUtils.DEFAULT_PAGE_SIZE;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepo projectRepo;
    private final ModelMapper modelMapper;

    public ProjectResDto create(ProjectCreateDto body) {
        Project project = new Project();
        project.setName(body.getName());
        project.setRepo(body.getRepo());
        projectRepo.save(project);
        return modelMapper.map(project, ProjectResDto.class);
    }

    public Page<Project> getProjects(Optional<Integer> pageSize, Optional<Integer> pageNumber) {
        Pageable paging = PageRequest.of(pageNumber.orElse(0), pageSize.orElse(DEFAULT_PAGE_SIZE));
        return projectRepo.findAll(paging);
    }
}

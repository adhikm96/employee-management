package com.employee.management.service;

import com.employee.management.dto.assignment.AssignmentDto;
import com.employee.management.entity.Employee;
import com.employee.management.entity.Project;
import com.employee.management.exception.NotFoundException;
import com.employee.management.repository.EmployeeRepo;
import com.employee.management.repository.ProjectRepo;
import com.employee.management.utils.ConstantUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final ProjectRepo projectRepo;
    private final EmployeeRepo employeeRepo;


    public String assign(AssignmentDto body) {
        Employee employee = employeeRepo.findById(body.getEmployeeId()).orElseThrow(() -> new NotFoundException("employee not found"));
        List<Project> existingProjects =  projectRepo.findAllByIdIn(body.getProjectIds());
        employee.addAllProject(existingProjects);
        employeeRepo.save(employee);
        return ConstantUtils.OK;
    }

    @Transactional
    public String unAssign(AssignmentDto body) {
        if (!employeeRepo.existsById(body.getEmployeeId())) throw new NotFoundException("employee not found");
        int updated = projectRepo.updateAllByIdInAndEmployeeId(body.getProjectIds(), body.getEmployeeId());
        if (updated == 0) {
            throw new NotFoundException("projects not found");
        }
        return ConstantUtils.OK;
    }
}

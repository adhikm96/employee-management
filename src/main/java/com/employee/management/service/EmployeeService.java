package com.employee.management.service;

import com.employee.management.dto.employee.*;
import com.employee.management.entity.Employee;
import com.employee.management.enums.Role;
import com.employee.management.exception.NotFoundException;
import com.employee.management.repository.EmployeeRepo;
import com.employee.management.repository.EmployeeSpecification;
import com.employee.management.utils.ConstantUtils;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.employee.management.utils.ConstantUtils.DEFAULT_PAGE_SIZE;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final ModelMapper modelMapper;

    private final RedisService redisService;

    public Employee getEmployeeByEmail(String email){
        return employeeRepo.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Employee not registered in the system"));
    }

    public String getRoleByEmail(String email){
        String role = redisService.getEmpRole(email);
        if (role != null && !role.isBlank()) return role;

        String dbRole = employeeRepo.findRoleByEmail(email);
        if (dbRole != null && !dbRole.isBlank()) redisService.setEmpRole(email, dbRole);
        return dbRole;
    }

    public EmployeeResDto create(EmployeeCreateDto body) {
        Employee employee = new Employee();
        employee.setEmail(body.getEmail());
        employee.setName(body.getName());
        employee.setBirthDate(body.getBirthDate());
        employee.setGender(body.getGender());
        employee.setRole(body.getRole());
        employee.setTeam(body.getTeam());
        employee.setPosition(body.getPosition());
        employee.setRecruitmentDate(body.getRecruitmentDate());
        employeeRepo.save(employee);

        redisService.setEmpRole(employee.getEmail(), employee.getRole().name());
        return modelMapper.map(employee, EmployeeResDto.class);
    }

    public EmployeeResDto getById(UUID empId) {
        String authEmpRole = SecurityUtils.getCurrentEmployeeRole();
        Optional<Employee> employee = employeeRepo.findById(empId);
        if (employee.isPresent()){
            if (authEmpRole != null){
                if (authEmpRole.equals("ROLE_"+Role.HR.name())){
                    return modelMapper.map(employee.get(), HrEmployeeResDto.class);
                } else if (authEmpRole.equals("ROLE_"+Role.PROJECT_MANAGER.name())) {
                    return modelMapper.map(employee.get(), PmEmployeeResDto.class);
                }
            }
        }
        throw new NotFoundException("employee not found");
    }

    public Page<EmployeeResDto> getEmployees(Optional<String> name, Optional<Role> role, Optional<UUID> projectId, Optional<Integer> pageSize, Optional<Integer> pageNumber) {
        String authEmpRole = SecurityUtils.getCurrentEmployeeRole();
        Pageable paging = PageRequest.of(pageNumber.orElse(0), pageSize.orElse(DEFAULT_PAGE_SIZE));
        Page<Employee> res = employeeRepo.findAll(EmployeeSpecification.filter(name, role, projectId), paging);
        List<EmployeeResDto> dtoList = new ArrayList<>();
        if (authEmpRole != null){
            if (authEmpRole.equals("ROLE_"+Role.HR.name())){
                dtoList = res.getContent().stream()
                        .map(emp -> modelMapper.map(emp, HrEmployeeResDto.class))
                        .collect(Collectors.toList());
            } else if (authEmpRole.equals("ROLE_"+Role.PROJECT_MANAGER.name())) {
                dtoList = res.getContent().stream()
                        .map(emp -> modelMapper.map(emp, PmEmployeeResDto.class))
                        .collect(Collectors.toList());
            }
        }
        return new PageImpl<>(dtoList, res.getPageable(), res.getTotalElements());
    }

    @Transactional
    public String evaluate(UUID id, EmployeeEvaluateDto body) {
        int updated = employeeRepo.updateEmployeeScore(id, body.getScore());

        if (updated == 0) {
            throw new NotFoundException("employee not found");
        }

        return ConstantUtils.OK;
    }

    public Employee profile() {
        return getEmployeeByEmail(SecurityUtils.getCurrentEmployeeEmail());
    }
}

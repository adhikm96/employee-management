package com.employee.management.seeder;

import com.employee.management.entity.Employee;
import com.employee.management.enums.Role;
import com.employee.management.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component(value = "primaryEmployeeSeeder")
@RequiredArgsConstructor
public class PrimaryEmployeeSeeder implements CommandLineRunner {

    @Value("${primary-employee-name}")
    private String employeeName;

    @Value("${primary-employee-email}")
    private String employeeEmail;

    @Value("${primary-employee-role}")
    private String employeeRole;

    private final EmployeeRepo employeeRepo;

    @Override
    public void run(String... args) throws Exception {
        if (!employeeRepo.existsByEmail(employeeEmail)){
            Employee employee = new Employee();
            employee.setName(employeeName);
            employee.setRole(Role.valueOf(employeeRole));
            employee.setEmail(employeeEmail);
            employeeRepo.save(employee);
        }

    }
}

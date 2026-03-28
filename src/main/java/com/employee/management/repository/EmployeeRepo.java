package com.employee.management.repository;

import com.employee.management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, UUID>, JpaSpecificationExecutor<Employee> {
    Optional<Employee> findByEmail(String email);

    @Query("SELECT role FROM Employee WHERE email= :email")
    String findRoleByEmail(String email);

    @Modifying()
    @Query("UPDATE Employee e SET e.score = :score WHERE e.id = :id")
    int updateEmployeeScore(UUID id, int score);

    boolean existsByEmail(String email);
}

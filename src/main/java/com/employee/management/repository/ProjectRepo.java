package com.employee.management.repository;

import com.employee.management.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.expression.spel.ast.OpAnd;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProjectRepo extends JpaRepository<Project, UUID> {

    List<Project> findAllByIdIn(List<UUID> projectIds);

    Optional<Project> findByName(String name);

    @Modifying
    @Query("UPDATE Project p SET p.employee.id = NULL WHERE p.id IN :projectIds AND p.employee.id = :employeeId")
    int UpdateAllByIdInAndEmployeeId(List<UUID> projectIds, UUID employeeId);

}

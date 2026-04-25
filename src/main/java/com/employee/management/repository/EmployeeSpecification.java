package com.employee.management.repository;

import com.employee.management.entity.Employee;
import com.employee.management.enums.Role;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EmployeeSpecification {


    public static Specification<Employee> filter(Optional<String> name, Optional<Role> role, Optional<UUID> projectId) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            name.ifPresent(s -> predicates.add(
                    cb.like(cb.lower(root.get("name")), "%" + s.toLowerCase() + "%")
            ));

            role.ifPresent(value -> predicates.add(cb.equal(root.get("role"), value)));

            projectId.ifPresent(value -> {
                Join<Object, Object> projectJoin = root.join("projects", JoinType.INNER);
                predicates.add(cb.equal(projectJoin.get("id"), value));
            });

            query.distinct(true);
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
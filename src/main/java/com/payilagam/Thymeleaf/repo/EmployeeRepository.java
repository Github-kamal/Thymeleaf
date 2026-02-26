package com.payilagam.Thymeleaf.repo;

import com.payilagam.Thymeleaf.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    long countByDept(String dept);
    long countByJoinDateAfter(LocalDateTime date);
}

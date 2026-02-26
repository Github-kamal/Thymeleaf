package com.payilagam.Thymeleaf.repo;

import com.payilagam.Thymeleaf.entity.AddressDetails;
import com.payilagam.Thymeleaf.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AddressDetailsRepository extends JpaRepository<AddressDetails, Long> {
    Optional<AddressDetails> findByEmployee(Employee employee);
}

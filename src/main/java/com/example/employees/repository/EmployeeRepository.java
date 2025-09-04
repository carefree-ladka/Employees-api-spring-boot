package com.example.employees.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employees.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    // Search by name containing (case-insensitive)
    Page<Employee> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

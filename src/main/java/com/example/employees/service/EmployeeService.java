package com.example.employees.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.employees.dto.EmployeeDTO;

public interface EmployeeService {

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeById(Long id);

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);

    void deleteEmployeeById(Long id);

    Page<EmployeeDTO> searchEmployees(String search, int page, int size, String sortBy, String direction);
}

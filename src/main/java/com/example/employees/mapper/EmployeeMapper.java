package com.example.employees.mapper;

import org.mapstruct.Mapper;

import com.example.employees.dto.EmployeeDTO;
import com.example.employees.entity.Employee;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeDTO toDTO(Employee employee);

    Employee toEntity(EmployeeDTO dto);
}

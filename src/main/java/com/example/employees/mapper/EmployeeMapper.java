package com.example.employees.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.example.employees.dto.EmployeeDTO;
import com.example.employees.entity.Employee;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeDTO toDTO(Employee employee);

    Employee toEntity(EmployeeDTO dto);

    // This method updates an existing Employee entity with values from DTO
    void updateEmployeeFromDTO(EmployeeDTO dto, @MappingTarget Employee entity);
}

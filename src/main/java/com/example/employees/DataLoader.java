package com.example.employees;

import org.springframework.boot.CommandLineRunner;

import com.example.employees.entity.Employee;
import com.example.employees.repository.EmployeeRepository;

public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    public DataLoader(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            employeeRepository.save(new Employee("Pawan", 27, "pawan@example.com", 60000.0));
            employeeRepository.save(new Employee("Priya", 28, "priya@example.com", 55000.0));
            employeeRepository.save(new Employee("Rahul", 30, "rahul@example.com", 50000.0));
            employeeRepository.save(new Employee("Neha", 35, "neha@example.com", 70000.0));
        }
    }
}

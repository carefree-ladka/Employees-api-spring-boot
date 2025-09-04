package com.example.employees.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.employees.entity.Employee;
import com.example.employees.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            log.info("⚡ Loading sample employees into database...");
            employeeRepository.save(
                    Employee.builder()
                            .name("Pawan")
                            .age(27)
                            .email("pawan@example.com")
                            .salary(60000.0)
                            .build());
            employeeRepository.save(
                    Employee.builder()
                            .name("Priya")
                            .age(28)
                            .email("priya@example.com")
                            .salary(55000.0)
                            .build());
            employeeRepository.save(
                    Employee.builder()
                            .name("Rahul")
                            .age(30)
                            .email("rahul@example.com")
                            .salary(50000.0)
                            .build());
            employeeRepository.save(
                    Employee.builder()
                            .name("Neha")
                            .age(35)
                            .email("neha@example.com")
                            .salary(70000.0)
                            .build());
            log.info("✅ Sample employees successfully loaded!");
        } else {
            log.info("ℹ️ Employees already exist in database. Skipping DataLoader...");
        }
    }
}

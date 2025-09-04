package com.example.employees.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DuplicateEmailException extends RuntimeException {
    private final String email;

    @Override
    public String getMessage() {
        return String.format("Employee with email '%s' already exists", email);
    }
}

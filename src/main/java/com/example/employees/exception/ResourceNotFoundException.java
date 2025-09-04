package com.example.employees.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ResourceNotFoundException extends RuntimeException {
    private final String resourceName;
    private final String fieldName;
    private final Object fieldValue;

    @Override
    public String getMessage() {
        return String.format("%s not found with %s : '%s'", resourceName, fieldName, fieldValue);
    }
}

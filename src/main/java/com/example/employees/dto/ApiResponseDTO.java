package com.example.employees.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDTO {
    private Long id;
    private String message;
    private LocalDateTime timestamp;

    public ApiResponseDTO(Long id, String message) {
        this.id = id;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}

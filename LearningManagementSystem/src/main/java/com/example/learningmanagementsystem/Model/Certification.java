package com.example.learningmanagementsystem.Model;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Certification {

    @NotEmpty(message = "id should not be empty")
    @Size(min = 2, message = "id should be at least 2 characters")
    private String id;

    @NotEmpty(message = "student name should not be empty")
    @Size(min = 3, message = "student name should be at least 3 characters")
    private String studentName;

    @NotEmpty(message = "title should not be empty")
    private String title;

    @NotNull(message = "score should not be null")
    @Min(value = 0, message = "score should be between 0 and 100")
    @Max(value = 100, message = "score should be between 0 and 100")
    private Integer score;

    @NotNull(message = "issue date should not be null")
    @PastOrPresent(message = "issue date should be today or in the past")
    private LocalDate issueDate;

    @NotNull(message = "expiry date should not be null")
    @Future(message = "expiry date should be in the future")
    private LocalDate expiryDate;

    @NotEmpty(message = "status should not be empty")
    @Pattern(regexp = "^(active|revoked)$", message = "status must be active or revoked")
    private String status;
}